package com.paquete;

import com.paquete.domain.Author;
import com.paquete.domain.Book;
import com.paquete.domain.ListContainerDataLibrary;
import com.paquete.domain.User;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DataBase implements ListContainerDataLibrary {

    //Esta clase solo contendrá los datos
    private static List<Author> authors=new ArrayList<>();
    private static List<Book> books=new ArrayList<>();
    private static List<User> users=new ArrayList<>();

    /*Aunque se puede realizar un consumo de API's o Bases de datos, de momento se realizará una sobrecarga del
    constructor para simular una pequeña base de datos*/

    /*La librería por default contendrá algunos ejemplos, sin embargo, debe de conciderarse la limpieza de la librería
     en siguientes avances */

    public DataBase() {
        authors.add(new Author("Irving", "Yalom",
                "Destacado psiquiatra y escritor estadounidense, conocido por su trabajo en psicoterapia y su enfoque humanista-existencial."));
        books.add(new Book("La fortaleza digital", new Author("Dan","Brown","luego lo explicamos"), 1998, "8489367019"));
        users.add(new User("francisco123", "francisco123@gmail.com", "qwerty123"));
    }

    @Override
    public List<Book> getBooks() {
        return books;
    }

    @Override
    public List<Author> getAuthors() {
        return authors;
    }

    @Override
    public List<User> getUsers() {
        return users;
    }

    @Override
    public void getBookList() {
        books.forEach(e->{
            System.out.println(e.toString());
        });
    }

    @Override
    public void getAuthorList() {
        authors.forEach(e->{
            System.out.println(e.toString());
        });
    }

    @Override
    public void getUserList() {
        users.forEach(e->{
            System.out.println(e.toString());
        });
    }


    @Override
    public void setAuthorBooks(Author author,List<Book> books) {
        authors.forEach(e->{
            if (Objects.equals(e,author)){
                e.setBooks(books);
            }
        });
    }
}

