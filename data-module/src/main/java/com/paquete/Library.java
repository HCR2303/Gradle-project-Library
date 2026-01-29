package com.paquete;

import jakarta.persistence.*;

public class Library implements AutoCloseable{
    // Fábrica para JPA
    private final EntityManagerFactory emf;


    public Library() {
        //Se establece la fábrica con el nombre del archivo de persistence.xml
        this.emf = Persistence.createEntityManagerFactory("LibraryMySQL");

    }

    public Books getBooks() {
        return new Books(emf.createEntityManager());
    }

    public Users getUsers() {
        return new Users(emf.createEntityManager());
    }

    public Authors getAutors() {
        return new Authors(emf.createEntityManager());
    }

    // Método para salir
    public void close() {
        if (emf.isOpen()) {
            emf.close();
        }
    }
}
