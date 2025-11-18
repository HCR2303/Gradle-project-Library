package com.paquete.domain;

import java.util.*;

public class User {

    private static int idUser=0;

    private String name;
    private String email;
    private String password;
    private List<Book> borrowedBooks;

    public User(String name, String email, String password, List<Book> borrowedBooks) {
        idUser=idUser++;
        this.name = name;
        this.email = email;
        this.password = password;
        this.borrowedBooks = new ArrayList<>(borrowedBooks);
    }

    public User(String name, String email, String password) {
        this.idUser=idUser++;
        this.name = name;
        this.email = email;
        this.password = password;
        this.borrowedBooks = new ArrayList<>();
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public void borrowBook(Book book){
        this.borrowedBooks.add(book);
    }

    public void returnBook(Book book){
        this.borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "Nombre: '" + name + '\'' +
                ", e-mail: '" + email + '\'' +
                ", Libros prestados: " + borrowedBooks.size()+1 +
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

        User user=(User) obj;
        String userName=(user.name==null)?null: user.name;
        String thisName=(this.name==null)?null:this.name;
        boolean names= Objects.equals(userName,thisName);

        String userEmail=(user.email==null)?null: user.email;
        String thisEmail=(this.email==null)?null:this.email;
        boolean mails=Objects.equals(userEmail,thisEmail);

        return Objects.equals(names,mails);
    }
}
