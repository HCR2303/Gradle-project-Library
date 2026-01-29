package com.paquete.domain;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name="usuarios")
public class User extends BaseEntity{
    @Column(name="email")
    private String email;
    @Column(name="userName")
    private String userName;
    @Column(name="password")
    private String password;
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "user_books", // 1. Nombre de la TABLA INTERMEDIA que se creará
            joinColumns = @JoinColumn(name = "user_id"), // 2. Columna que apunta a MÍ (Usuario)
            inverseJoinColumns = @JoinColumn(name = "book_id") // 3. Columna que apunta al OTRO (Libro)
    )
    private List<Book> borrowedBooks;

    public User() {}
    //--------> CONSTRUCTOR <--------------
    public User(String name, String email, String userName, String password) {
        super(name);
        this.email = email;
        this.userName = userName;
        this.password = password;
        this.borrowedBooks = new ArrayList<>();
    }

    //------> GETTERS y SETTERS <-----------
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    @Override
    public boolean equals(Object obj) {
        if (this==obj){
            return true;
        }
        if (obj==null || getClass()!=obj.getClass()){
            return false;
        }

        User user=(User) obj;
        String userName=(user.userName==null)?"no": user.userName;
        String thisName=(this.userName==null)?"no":this.userName;
        boolean names= Objects.equals(userName,thisName);

        String userEmail=(user.email==null)?"no": user.email;
        String thisEmail=(this.email==null)?"no":this.email;
        boolean mails=Objects.equals(userEmail,thisEmail);

        return Objects.equals(names,mails);
    }

    public void solicitudeBook(Book book){
        if (this.borrowedBooks.contains(book)){
            System.out.println("Usted ya cuenta con este libro");
        }
        this.borrowedBooks.add(book);
        book.getUsersWithThisBook().add(this);
    }

    public void returnBook(Book book){
        if (this.borrowedBooks.contains(book)){
            System.out.println("Usted ya cuenta con este libro");
        }
        this.borrowedBooks.add(book);
        book.getUsersWithThisBook().add(this);
    }

    @Override
    public String toString() {
        return "User{" +
                "Nombre='" + this.name + '\'' +
                "E-mail='" + this.email + '\'' +
                ", Usuario='" + this.userName + '\'' +
                '}';
    }
}
