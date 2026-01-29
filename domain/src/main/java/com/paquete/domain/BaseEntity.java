package com.paquete.domain;

import jakarta.persistence.*;

@MappedSuperclass //Se utiliza en lugar de "Entity" para que no se cree una nueva collección de datos
//sino una identidad de columnas generalizada para varias extenciones de la clase (implementaciones)
public abstract class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    @Column(name="nombre")
    protected String name;

    public BaseEntity(String name) {
        this.name = name;
    }
    public BaseEntity() { //Se requiere para JPA
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "ID=" + id +", Nombre='" + name + '\'';
    }
}
