package com.paquete;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;
//Clase que provee de la generalidad para métodos de bases de datos
//Se implementa la obligación de transacciones básicas CRUD
//Se implementa Autoclosable para evitar olvidos de cierre
public abstract class LibraryModel<T> implements CRUDMethods<T>,AutoCloseable {
    protected EntityManager em;
    private Class<T> type; // Necesario para que JPA busque opciones (Book.class, User.class...)

    public LibraryModel(EntityManager em, Class<T> type) {
        this.em = em;
        this.type = type;
    }

    @Override
    public T save(T elemento) {
        EntityTransaction transaction= em.getTransaction();
        try {
            transaction.begin();
            em.persist(elemento); //PERSIST
            em.getTransaction().commit();
            return elemento;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    @Override
    public T update(T elemento) {
        EntityTransaction transaction= em.getTransaction();
        try {
            transaction.begin();
            em.merge(elemento); //MERGE
            transaction.commit();
            return elemento;
        }catch (Exception e){
            transaction.rollback();
            throw e;
        }
    }

    @Override
    public boolean delete(T elemento) {
        EntityTransaction transaction= em.getTransaction();
        try {
            transaction.begin();
            em.remove(elemento); //REMOVE
            transaction.commit();
            return true;
        }catch (Exception e){
            transaction.rollback();
            throw e;
        }
    }

    @Override
    public T getByID(int id) {
        EntityTransaction transaction= em.getTransaction();
        return em.find(this.type,id);
    }

    @Override
    public List<T> getList(Class<T> type) {

        CriteriaBuilder cb= em.getCriteriaBuilder();
        CriteriaQuery<T> cq=cb.createQuery(type);

        Root<T> rootEntry= cq.from(type);
        CriteriaQuery<T> select= cq.select(rootEntry);

        TypedQuery<T> query=em.createQuery(select);

        List<T> tabla;
        tabla=query.getResultList();

        return tabla;
    }

    //Este es el método que se implementa de "Autoclosable"
    @Override
    public void close() throws Exception {
        if (em.isOpen()){
            em.close();
        }
    }
}
