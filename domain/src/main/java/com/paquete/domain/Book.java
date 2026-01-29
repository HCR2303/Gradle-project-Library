package com.paquete.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name="libros")
public class Book extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Author author;

    @Column(name="año")
    private int year;
    @Column(name="isbn")
    private String isbn;
    @Column(name="stock")
    private int stock;


    @ManyToMany(mappedBy = "borrowedBooks")
    private List<User> usersWithThisBook;

    public Book() {}
    public Book( String name, Author author, int year, String isbn, int stock) {
        super( name);
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.stock = stock;
        this.usersWithThisBook = new ArrayList<>();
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

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<User> getUsersWithThisBook() {
        return usersWithThisBook;
    }

    public void setUsersWithThisBook(List<User> usersWithThisBook) {
        this.usersWithThisBook = usersWithThisBook;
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
        String bookName=(book.isbn==null)?"null":book.isbn;
        String thisName=(this.isbn==null)?"null":this.isbn;

        return Objects.equals(bookName.toLowerCase(),thisName.toLowerCase());
    }

    public void increseStock(){
        this.stock++;
    }

    public void decreseStock(){
        if (this.stock<=0){
            throw new IllegalStateException("No hay stock disponible");
        }
        this.stock--;
    }

    @Override
    public String toString() {
        return "Book{" +
                "Autor=" + this.author +
                ", Año=" + this.year +
                ", ISBN='" + this.isbn + '\'' +
                ", Existencias=" + this.stock +
                '}';
    }
}
