package com.paquete.domain;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class Author {

    private static int idAuthor=0;

    private String name;
    private String lastName;
    private String biography;
    private List<Book> books;

    public Author(String name, String lastName, String biography, List<Book> books) {
        idAuthor=idAuthor++;
        this.name = name;
        this.lastName = lastName;
        this.biography = biography;
        this.books = new ArrayList<>(books);
    }

    public Author(String name, String lastName, String biography) {
        idAuthor=idAuthor++;
        this.name = name;
        this.lastName = lastName;
        this.biography = biography;
        this.books = new ArrayList<>();
    }
    public Author(String name, String lastName) {
        this.name = name;
        this.lastName = lastName;
        this.books = new ArrayList<>();
    }

    public int getIdAuthor() {
        return idAuthor;
    }

    public void setIdAuthor(int idAuthor) {
        this.idAuthor = idAuthor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) { this.books = books; }

    @Override
    public String toString() {
        return "Author{" +
                "Nombre: " + name + lastName +
                ", No. publicaciones: " +  books.size()+1 +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this==obj){
            return true;
        }
        if (obj==null || getClass()!=obj.getClass()){
            return false;
        }

        Author author=(Author) obj;
        String authorName= (author.name==null) ? null: author.name.toLowerCase().trim();
        String thisName=(this.name==null)?null:this.name.toLowerCase().trim();
        boolean names=Objects.equals(authorName,thisName);

        String authorLastName= (author.lastName==null) ? null: author.lastName.toLowerCase().trim();
        String thisLastName=(this.lastName==null)?null:this.lastName.toLowerCase().trim();
        boolean lastNames=Objects.equals(authorLastName,thisLastName);

        return Objects.equals(names,lastNames);
    }
}

