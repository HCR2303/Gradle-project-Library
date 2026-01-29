package com.paquete;

import com.paquete.domain.Author;
import com.paquete.domain.Book;
import com.paquete.domain.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibaryService {

    private static Object connectionThread=new Object();
    private static volatile LibaryService instance;
    private final Library library;

    //------> CONSTRUCTOR DE SERVICIO <----------
    private LibaryService() {
        this.library = new Library();
    }

    //---------> SE REALIZA UNA VERIFICACIÓN DE UNICA INSTANCIACIÓN <-------
    // Patron de diseño SINGLETON
    public static LibaryService getInstance() {
        //Se requiere una verificación de existencia de la instancia
        if (instance==null){
            //para evitar las instanciaciones por multihilo se crea un bloqueo con "sinchronized"
            synchronized (LibaryService.class) {
                //Se realiza un double-check para evitar una condición carrera
                if (instance==null){
                    instance=new LibaryService();
                    return instance;
                }
            }
        }
        return instance;
    }

    public Library getLibrary() {
        return library;
    }

    public boolean registerUser(String name, String nickName, String email, String password) throws Exception {

        try (Users users = library.getUsers()) {

            User user = new User(name,email,nickName, password);

            Optional<User> existingUser = DBThread.executeQuery(connectionThread,()->{
                return users.exists(user);
            });


            if (existingUser.isPresent()) {
                System.out.println("Error: El usuario ya existe (Nick o Email duplicado)");
                return false;
            }
            System.out.println("Usuario registrado exitosamente");
            DBThread.executeAction(connectionThread,()->users.save(user));
            System.out.println(user);
            return true;
        }

    }

    public boolean deleteUser(int idUser) throws Exception {
        try (Users users = library.getUsers()) {
            Optional<User> user= DBThread.executeQuery(connectionThread,()-> {
                return users.getById(idUser);
            });
            if (user.isPresent()) {
                DBThread.executeAction(connectionThread,()->users.delete(user.get()));
                System.out.println("Eliminación realizada exitosamente");
                return true;
            }
            System.out.println("El usuario seleccionado no existe");
            return false;
        }
    }

    public boolean registerBook(Book book) throws Exception {

        try (Authors authors = library.getAutors();
             Books books = library.getBooks()) {

            Author newAuthorData = new Author(book.getAuthor().getName(), book.getAuthor().getLastName());


            Optional<Author> existingAuthor = DBThread.executeQuery(connectionThread, () -> {
                return authors.exists(newAuthorData);
            });

            Author finalAuthor;

            if (existingAuthor.isPresent()) {
                finalAuthor = existingAuthor.get();
            } else {
//                boolean authorSaved = DBThread.executeAction(connectionThread, () -> {
//                    try {
//                        registerAuthor(newAuthorData);
//                    } catch (Exception e) {
//                        throw new RuntimeException(e);
//                    }
//                });
                DBThread.executeAction(connectionThread,()->authors.save(newAuthorData));
                Optional<Author> authorSaved=DBThread.executeQuery(connectionThread,()->{
                    return authors.exists(newAuthorData);
                });
                if (authorSaved.isEmpty()) return false;
                finalAuthor = authorSaved.get();
            }

            book.setAuthor(finalAuthor);

            Boolean bookExists = DBThread.executeQuery(connectionThread, () -> {
                return books.exists(book).isPresent();
            });

            if (Boolean.FALSE.equals(bookExists)) {

                boolean bookSaved = DBThread.executeAction(connectionThread, () -> {
                    books.save(book);
                });

                return bookSaved;
            } else {
                System.out.println("El libro ya existe.");
            }
        }
        return false;
    }

    public boolean registerAuthor(Author author) throws Exception {
        String name = author.getName();
        String lastName = author.getLastName();
        String biography = author.getBiography();

        try (Authors authors = library.getAutors()) {

            Optional<Author> author1=DBThread.executeQuery(connectionThread,()->{
                return authors.exists(author);
            });

            if (author1.isPresent()) {
                if (!author.getBiography().equals(biography) || biography=="Sin datos") {
                    System.out.println("Se actualizó la biografía");
                    DBThread.executeAction(connectionThread,()-> {
                        authors.update(author1.get());
                    });
                }
                return false;
            }else{
                DBThread.executeAction(connectionThread,()->{
                    authors.save(author1.get());
                });
                return true;
            }
        }
    }

    public boolean borrowBooktoUser(User user, int idBook) {
        try (Users users = library.getUsers()){
            Books books = library.getBooks();

            Optional<Book> bookToUser =DBThread.executeQuery(connectionThread,()->{
                return books.getBookById(idBook);
            });
            Optional<User> userFound= DBThread.executeQuery(connectionThread,()->{
                return users.exists(user);
            });
            if  (bookToUser.isPresent() && userFound.isPresent()) {

                userFound.get().solicitudeBook(bookToUser.get());
                bookToUser.get().decreseStock();

                DBThread.executeAction(connectionThread,()->{ users.update(userFound.get());});
                DBThread.executeAction(connectionThread,()->{ books.update(bookToUser.get());});
                System.out.println("Préstamo exitoso");
                return true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public boolean returnBook(User user, int idBook) {
        try (Users users = library.getUsers()){
            Books books = library.getBooks();

            Optional<Book> bookFromUser =DBThread.executeQuery(connectionThread,()->{
                return books.getBookById(idBook);
            });
            Optional<User> userFound=DBThread.executeQuery(connectionThread,()->{
                return users.exists(user);
            });

            if  (bookFromUser.isPresent() && userFound.isPresent()) {
                userFound.get().returnBook(bookFromUser.get());
                bookFromUser.get().decreseStock();

                DBThread.executeAction(connectionThread,()->{users.update(userFound.get());});
                DBThread.executeAction(connectionThread,()->{books.update(bookFromUser.get());});
                System.out.println("Devolución exitosa");
                return true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public Optional<User> signInUser(String nickName, String password){
        try (Users users=library.getUsers()){
            Optional<User> user=DBThread.executeQuery(connectionThread,()->{
                return users.confirmUser(nickName, password);
            });
            if (user.isPresent()){
                return user;
            }
        }catch (Exception e){
            throw new RuntimeException(e);

        }
        return Optional.empty();
    }

    public List<Book> borrowedUserBooks(int idUser) {
        try (Users users=library.getUsers()){
            User user= users.getById(idUser).get();
            List<Book> books= DBThread.executeQuery(connectionThread,()-> {
                return user.getBorrowedBooks();
            });
            return books;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Book> booksByTitle(String title) {

        try (Books books=library.getBooks()) {
           DBThread.executeQuery(connectionThread,()-> {
               return books.FindByTitle(title);
           });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return new ArrayList<>();
    }

    public void setUserPassword(User user,String password) {
        try (Users users=library.getUsers()){
            Optional<User> user1 =DBThread.executeQuery(connectionThread,()->{
                return users.getById(user.getId());
            });
            if (user1.isPresent()) {
                user1.get().setPassword(password);
                DBThread.executeAction(connectionThread,()->{
                    users.update(user1.get());
                });
                System.out.println("Contraseña actualizada");
            }
            System.out.println("No se ha podido actualizar contraseña");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setUserNickName(User user,String nickname) {
        try (Users users=library.getUsers()){
            Optional<User> user1 =DBThread.executeQuery(connectionThread,()->{
                return users.getById(user.getId());
            });
            if (user1.isPresent()) {
                user1.get().setUserName(nickname);
                DBThread.executeAction(connectionThread,()->{users.update(user1.get());});
                System.out.println("Nombre de usuario actualizado");
            }
            System.out.println("No se ha podido actualizar nombre de usuario");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteBook(int idBook) throws Exception {
        try(Books books=library.getBooks()){
            Optional<Book> book=DBThread.executeQuery(connectionThread,()->{
                return books.getBookById(idBook);
            });
            if  (book.isPresent()) {
                DBThread.executeAction(connectionThread,()->{ books.delete(book.get());});
                return true;
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        return false;
    }

    public void shutdown() {
        library.close();
    }
}
