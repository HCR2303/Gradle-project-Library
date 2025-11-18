package com.paquete.domain;

import java.util.Objects;

public class Book {

    private static int idBook=0;


    private String title;
    private Author author;
    private int year;
    private String isbn;

    public Book(String title, Author author, int year, String isbn) {
        idBook=idBook++;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
    }

    public int getIdBook() {
        return idBook;
    }

    public void setIdBook(int idBook) {
        this.idBook = idBook;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return "Book{" +
                "Título: '" + title + '\'' +
                ", Escrito por: '" + author.getName() +" "+author.getLastName()+ '\'' +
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
        Book book=(Book) obj;
        String bookName=(book.isbn==null)?null:book.isbn;
        String thisName=(this.isbn==null)?null:this.isbn;

        return Objects.equals(bookName,thisName);
    }
}
