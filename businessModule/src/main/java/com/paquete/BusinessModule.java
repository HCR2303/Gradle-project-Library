package com.paquete;
import com.paquete.domain.Author;
import com.paquete.domain.Book;
import com.paquete.domain.Library;
import com.paquete.domain.User;
import java.io.BufferedReader;

import java.io.IOException;
import java.io.InputStreamReader;

import java.util.*;

public class BusinessModule {
    static DataBase dataBase=new DataBase();
    static Library library=new Library(dataBase);
    public static void bienvenida(){
        System.out.println("-----Bienvenid@ a la biblioteca JAVA-----");}
    public Optional<String> printOptions(String... options) throws IOException {
        int index=0;
        Optional<String> selection=Optional.empty();
        List<String> validOptions=new ArrayList<>();
        for (String option:options){
            index++;
            validOptions.add(String.valueOf(index));
            System.out.println(index+". "+option);
        }

        boolean trying=false;

        while (!trying){
            selection= Optional.of(stringSolicitude("Elige una opción"));
            trying=validOptions.contains(selection.get());

        }
        return selection;
    }


    public boolean userRegistered() throws IOException {
        boolean registered=questionYN("¿Eres un usuario registrado?");
        return registered;
    }
    public Optional<User> signIn() throws IOException, InterruptedException {
        Optional<User> userEntring=Optional.empty();
        boolean userEntry=false;
        String responseUsername="";

        responseUsername=stringSolicitude("Ingresa tu nombre de usuario");
        Optional<User> compare= library.searchUser(responseUsername);

        if (compare.isPresent()){

            boolean trying=true;
            while (trying){

                userEntry=verifyPassword(compare.get());

                if (userEntry){
                    userEntring=Optional.of(compare.get());
                    trying=false;
                }else {
                    trying=questionYN("¿Deseas intentar de nuevo?");
                    if (!trying){
                        userEntry=false;
                    }
                }
            }
        }else {
            System.out.println("Lo sentimos, su usuario no se encuentra registrado");
            userEntring= newAccount();
        }
        return userEntring;
    }
    public Optional<User> newAccount () throws IOException {
        boolean createResponse=questionYN("¿Deseas crear una cuenta nueva?");
        Optional<User> newUser=Optional.empty();
        boolean trying=true;
        while (trying) {

            Optional<String> name=Optional.empty();
            Optional<String> email=Optional.empty();
            Optional<String> password=Optional.empty();
            if (createResponse) {

                name=Optional.of(stringSolicitude("Ingresa tu nombre de usuario"));
                email=Optional.of(stringSolicitude("Ingresa tu email"));
                password=Optional.of(stringSolicitude("Ingresa tu password"));
                newUser=Optional.of(new User(name.get(), email.get(), password.get()));
                boolean coincidence = dataBase.getUsers().contains(newUser.get());

                if (coincidence) {
                    library.addElement(newUser.get());
                    trying=false;
                    System.out.println("Se ha creado el usuario " + name.get());
                } else {
                    newUser=Optional.empty();
                    System.out.println("Lo sentimos, el usuario " + name.get() + " ya existe");
                    trying=questionYN("¿Desea intentarlo de nuevo?");
                }
            }else{
                farewell();
            }
        }
        return newUser;
    }
    public boolean deleteAccount (User user) throws IOException, InterruptedException {
        boolean deleted=false;
        boolean confirmation=questionYN("¿Estas seguro de eliminar el usuario actual?");
        if (confirmation){
            if (dataBase.getUsers().contains(user)){
                dataBase.getUsers().remove(user);
                deleted=true;
            }
        }
        return deleted;
    }
    public boolean addNewAuthor () throws IOException {
        boolean addition=false;
        String name=stringSolicitude("Ingresa el nombre: ");
        String lastName=stringSolicitude("Ingresa el apellido: ");
        /*Después de ingresar el nombre y apellido se deben buscar coincidencias en la DB*/
        boolean trying= coincidenceAthor(name,lastName);
        if (!trying){
            String biography=stringSolicitude("Ingresa la biografía: ");
            Author newAuthor=new Author(name,lastName,biography);
            library.addElement(newAuthor);
        }
        return addition;
    }

    public boolean addBookLibrary () throws IOException {
        boolean addition=false;
        String title=stringSolicitude("Ingresa el título: ");
        Optional<List<Book>> bookListLibrary=Optional.of(library.searchBook(title));
        if (bookListLibrary.isEmpty()){
            String authorName=stringSolicitude("Ingresa el nombre del autor: ");
            String authorLastName=stringSolicitude("Ingresa el apellido del autor: ");
            boolean trying=coincidenceAthor(authorName,authorLastName);
            if (!trying){
                int year= Integer.parseInt(stringSolicitude("Ingresa el año de publicación: "));
                String isbn=stringSolicitude("Ingresa el ISBN: ");
                Book newBook=new Book(title,new Author(authorName,authorLastName),year,isbn);
                System.out.println("Se añadirá el siguiente libro a la base de datos: \n"+newBook.toString());
                addition=questionYN("¿Es correcto?");
                if (addition){
                    library.addElement(newBook);
                }else {
                    addition=false;
                }
            }
        }
        return addition;
    }
    public void solicitudeBook(User user, Book book){
        List<Book> bookListUser=user.getBorrowedBooks();

        user.borrowBook(book);
        library.deleteElement(book);
        System.out.println("Se ha actualizado lista de libros prestados de "+ user.getName());
        if (!bookListUser.isEmpty()){
            for (Book e:bookListUser){
                System.out.println(e.toString());
            }
        }

    }
    public void returnBook(User user) throws IOException {


        List<Book> userBooks=user.getBorrowedBooks();

        List<String> options=new ArrayList<>();
        List<Book> objectList=new ArrayList<>();

        for (Book e: userBooks){
            options.add(e.getTitle());
            objectList.add(e);
        }
        String[] optionsMenu=options.toArray(new String[0]);

        Optional<String> numberSelection=Optional.empty();
        if(optionsMenu.length>0){
            numberSelection=Optional.of((printOptions(optionsMenu)).get());

        }else {
            System.out.println("Aun no tienes libros de esta biblioteca");
        }
        if (numberSelection.isPresent()){
            int selectionNumber=Integer.parseInt(numberSelection.get())-1;
            Optional<Book> selection= Optional.of(objectList.get(selectionNumber));
            user.returnBook(selection.get());
            library.addElement(selection.get());
            System.out.println("Se ha devuelto el libro correctamente");
        }
    }
    public Optional<Object> searchSelection(String type) throws IOException {
        Optional<Object> selection=Optional.empty();

        List<String> options=new ArrayList<>();
        List<Object> objectList=new ArrayList<>();

        switch (type){
            case "book"->{
                String arg=stringSolicitude("Ingresa tu búsqueda");
                for (Book e: dataBase.getBooks()){
                    String title=e.getTitle().toLowerCase().trim();
                    if(Objects.equals(title,arg)){
                        options.add(e.getTitle());
                        objectList.add(e);
                    }
                }
            }
            case "author"->{
                for (Author e: dataBase.getAuthors()){
                    String nameAuthor=stringSolicitude("Ingresa el nombre del autor");
                    String lastNameAuthor=stringSolicitude("Ingresa el apellido del autor");
                    Author searchedAuthor=new Author(nameAuthor,lastNameAuthor);
                    if (Objects.equals(e,searchedAuthor)){
                        if (!e.getBooks().isEmpty()){
                            System.out.println("Estos son los libros encontrados de "
                                    +e.getName()
                                    +" "+ e.getLastName());
                            for (Book book:e.getBooks()){
                                options.add(book.getTitle());
                                objectList.add(book);
                            }
                        }
                    }
                }
            }
            case "user"->{
                String arg=stringSolicitude("Ingresa tu búsqueda");
                for (User e:dataBase.getUsers()){
                    String name=e.getName().toLowerCase().trim();
                    if (Objects.equals(name,arg)){
                        options.add(e.getName());
                        objectList.add(e);
                    }
                }
            }
            default -> System.out.println("Error de búsqueda");
        }

        String[] optionsMenu=options.toArray(new String[0]);

        Optional<String> numberSelection=Optional.empty();
        if(optionsMenu.length>0){
            numberSelection=Optional.of((printOptions(optionsMenu)).get());
        }else {
            System.out.println("No se encontraron resultados relacionados");
        }

        if (numberSelection.isPresent()){
            int selectionNumber=Integer.parseInt(numberSelection.get())-1;
            selection= Optional.of(objectList.get(selectionNumber));
        }

        return selection;
    }



    public void farewell(){
        System.out.println("Muchas gracias por visitar la Biblioteca Java");
        System.out.println("nos vemos pronto!!!");
        System.exit(0);
    }

    public boolean verifyPassword(User user) throws IOException {
        boolean sign=false;
        String password=stringSolicitude("Ingresa tu contraseña");
        String coincidence = user.getPassword();
        if (coincidence.equals(password)) {
            sign=true;
        }
        return sign;
    }
    //Se utiliza para realizar el bucle de una pregunta hasta que la respuesta sea válida
    public boolean questionYN(String question) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        boolean result=false;
        boolean salir=true;
        while (salir){
            String response="";

            System.out.print(question + " (S/N): ");
            response = reader.readLine();
            response= String
                    .valueOf(response.charAt(0))
                    .toLowerCase();
            System.out.println("\n");
            if (response.equals("s") || response.equals("n")){
                salir=false;
                if (response.equals("s")){
                    result=true;
                }
            }
        }
        return result;
    }
    //Se utiliza para realizar peticiones y guardar respuesta
    private String stringSolicitude(String solicitude) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        Optional<String> response=Optional.empty();
        while (response.isEmpty()){
            System.out.print(solicitude + ": ");
            response = Optional.of(String.valueOf(reader.readLine()));
        }
        return response.get().toLowerCase().trim();
    }

    //Al contrario de la repetición de usuarios en los autores se requiere doble verificación
    //por nombre y por apellido
    private boolean coincidenceAthor(String name, String lastName){
        boolean coincidence=false;
        name=name.toLowerCase().trim();
        lastName=lastName.toLowerCase().trim();
        List<Author> authorList=library.searchAuthor(name);
        for (Author a:authorList){
            String aLastName=a.getLastName().toLowerCase().trim();
            if (aLastName.equals(lastName)){
                coincidence=true;
            }
        }
        return coincidence;
    }

    //Validacion de errores
    public User ingress() throws IOException, InterruptedException {
        Optional<User> user=signIn();
        if (user.isEmpty()){
            throw new IOException("El usuario o la contraseña no coinciden");
        }else {
            System.out.println("Ingreso exitoso");
            return user.get();
        }
    }
    public static User createNewUser() throws IOException {
        BusinessModule businessModule=new BusinessModule();
        Optional<User> user=businessModule.newAccount();
        if (user.isEmpty()){
            throw new IOException("Error al crear usuario nuevo");
        }else {
            System.out.println("Creación exitosa");
            return user.get();
        }
    }
}