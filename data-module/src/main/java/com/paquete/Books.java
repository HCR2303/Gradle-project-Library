package com.paquete;

import com.paquete.domain.Author;
import com.paquete.domain.Book;
import com.paquete.domain.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Books extends LibraryModel<Book>{

    public Books(EntityManager em) {
        super(em, Book.class);
    }
    //Proceso para obtener libros por título
    public List<Book> FindByTitle(String title){

        String jpql = "SELECT b FROM Book b WHERE LOWER(b.name) LIKE :title";

        return em.createQuery(jpql, Book.class)

                .setParameter("title", "%" + title.toLowerCase() + "%")
                .getResultList();

    }

    //Proceso para obtener libros por nombre de autor
    public List<Book> getBooksByAuthor(Author author) {

        String jpql = "SELECT b FROM Book b WHERE b.author = :author";
        return em.createQuery(jpql, Book.class)
                .setParameter("author", author)
                .getResultList();

    }
    public Optional<Book> getBookById(int id) {
        try{
            String jpql = "SELECT b FROM Book b WHERE b.Id = :idBook";
            Book book=em.createQuery(jpql, Book.class)
                    .setParameter("idBook", id)
                    .getSingleResult();
            return Optional.of(book);
        }catch(NoResultException e){
            return Optional.empty();
        }
    }

    public Optional<Book> exists(Book book) {
        try {
            String jpql = "SELECT b FROM Book b WHERE LOWER(b.name) = :title AND LOWER(b.author.name) = :author";

            Book busqueda = em.createQuery(jpql, Book.class)
                    .setParameter("title", book.getName().toLowerCase())
                    .setParameter("author", book.getAuthor().getName().toLowerCase())
                    .getSingleResult();

            return Optional.of(busqueda);
        }catch(NoResultException e){
            return Optional.empty();
        }
    }


}
