package com.paquete.domain;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name="autores")
public class Author extends BaseEntity{
    @Column(name="apellido")
    private String lastName;
    @Column(name="biografia")
    private String biography;
    @OneToMany(mappedBy = "author")
    private List<Book> books;


    protected Author() {} //Vacío para JPA

    public Author(String name, String lastName, String biography) {
        super(name);
        this.lastName = lastName;
        this.biography = biography;
        this.books = new ArrayList<>();
    }
    public Author(String name, String lastName) {
        super(name);
        this.lastName = lastName;
        this.biography = "Sin datos";
        this.books = new ArrayList<>();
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

    public void setBooks(List<Book> books) {
        this.books = books;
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
        String authorName= (author.name==null) ? "no": author.name.toLowerCase().trim();
        String thisName=(this.name==null)?"no":this.name.toLowerCase().trim();
        boolean names=Objects.equals(authorName.toLowerCase(),thisName.toLowerCase());

        String authorLastName= (author.lastName==null) ? "no": author.lastName.toLowerCase().trim();
        String thisLastName=(this.lastName==null)?"no":this.lastName.toLowerCase().trim();
        boolean lastNames=Objects.equals(authorLastName.toLowerCase(),thisLastName.toLowerCase());

        return Objects.equals(names,lastNames);
    }

    @Override
    public String toString() {
        return "Author{" +
                "Nombre='" + this.name + '\'' +
                "Apellido='" + this.lastName + '\'' +
                '}';
    }
}

