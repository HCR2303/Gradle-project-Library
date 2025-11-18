package com.paquete.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Library {

    private ListContainerDataLibrary dataLibrary;

    public Library(ListContainerDataLibrary dataLibrary) {
        this.dataLibrary = dataLibrary;

    }

    //Métodos para añadir
    public void addElement(Object elemento){

        switch (elemento){
            case Book libro ->{
                dataLibrary.getBooks().add(libro);
            }
            case User usuario ->{
                dataLibrary.getUsers().add(usuario);
            }
            case Author autor ->{
                dataLibrary.getAuthors().add(autor);
            }
            default -> System.out.println("Error al añadir elemento");
        }
    }

    //Métodos para añadir
    public void deleteElement(Object elemento){

        switch (elemento){
            case Book libro ->{
                dataLibrary.getBooks().add(libro);
            }
            case User usuario ->{
                dataLibrary.getUsers().add(usuario);
            }
            case Author autor ->{
                dataLibrary.getAuthors().add(autor);
            }
            default -> System.out.println("Error al añadir elemento");
        }
    }

    //Métodos para buscar

    /***
     * Método para buscar por autor
     * @param arg
     * @return
     */
    public List<Author> searchAuthor(String arg){
        String argCasted=arg.toLowerCase().trim();
        List<Author> autores= dataLibrary.getAuthors();
        List<Author> resultado=new ArrayList<>();
        for (Author author:autores){
            String compare=author.getName().toLowerCase().trim();
            if (argCasted.equals(compare)){
                resultado.add(author);
            }
        }
        return resultado;
    }

    /***
     * Método para buscar por libro
     * @param arg
     * @return
     */
    public List<Book> searchBook(String arg){
        String argCasted=arg.toLowerCase().trim();
        List<Book> books= dataLibrary.getBooks();
        List<Book> resultado=new ArrayList<>();
        for (Book book:books){
            String compare=book.getTitle().toLowerCase().trim();
            if (argCasted.equals(compare)){
                resultado.add(book);
            }
        }
        return resultado;
    }

    /***
     * Método para buscar por usuario
     * @param arg
     * @return
     */
    public Optional<User> searchUser(String arg){
        String argCasted=arg.toLowerCase().trim();
        List<User> users= dataLibrary.getUsers();
        Optional<User> resultado = Optional.empty();
        for (User user:users){
            String compare=user.getName().toLowerCase().trim();
            if (argCasted.equals(compare)){
                resultado=Optional.of(user);
            }
        }
        return resultado;
    }

}
