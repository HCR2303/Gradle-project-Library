package com.paquete;

import com.paquete.domain.Author;
import com.paquete.domain.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.Optional;

public class Authors extends LibraryModel<Author>{

    public Authors(EntityManager em) {
        super(em, Author.class);
    }

    public Optional<Author> exists(Author candidate) {

        try {
            String jpql = "SELECT a FROM Author a WHERE LOWER(a.name) = :name AND LOWER(a.lastName) = :lastName";

            Author rp = em.createQuery(jpql, Author.class)
                    .setParameter("name", candidate.getName().toLowerCase())
                    .setParameter("lastName", candidate.getLastName().toLowerCase())
                    .getSingleResult();
            return Optional.of(rp);

        }catch(NoResultException e){
            return Optional.empty();
        }

    }


}
