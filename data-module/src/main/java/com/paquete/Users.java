package com.paquete;

import com.paquete.domain.User;
import jakarta.persistence.*;


import java.util.Optional;

public class Users extends LibraryModel<User> {

    public Users(EntityManager em) {
        super(em, User.class);
    }

    public Optional<User> exists(User candidate) {

        try {
            String jpql = "SELECT u FROM User u WHERE LOWER(u.userName) = :nick OR LOWER(u.email) = :mail";

            User rp = em.createQuery(jpql, User.class)
                    .setParameter("nick", candidate.getUserName().toLowerCase())
                    .setParameter("mail", candidate.getEmail().toLowerCase())
                    .getSingleResult();
            return Optional.of(rp);
        }catch(NoResultException | NonUniqueResultException e){
            return Optional.empty();
        }

    }

    public Optional<User> getById(int id) {

        try {
            String jpql = "SELECT u FROM User u WHERE u.id = :id";

            Optional<User> rp =Optional.of( em.createQuery(jpql, User.class)
                    .setParameter("id", id)
                    .getSingleResult());
            return rp;
        }catch(NoResultException | NonUniqueResultException e){
            return Optional.empty();
        }

    }

    public Optional<User> getNickname(String nickname) {

        try {
            String jpql = "SELECT u FROM User u WHERE LOWER(u.userName) = :nick";

            Optional<User> rp =Optional.of( em.createQuery(jpql, User.class)
                    .setParameter("nick", nickname.toLowerCase())
                    .getSingleResult());
            return rp;
        }catch(NoResultException | NonUniqueResultException e){
            return Optional.empty();
        }

    }

    public Optional<User> confirmUser(String nickname, String password) {

        try {
            String jpql = "SELECT u FROM User u WHERE LOWER(u.userName) = :nick AND LOWER(u.password) = :password";

            User user = em.createQuery(jpql, User.class)
                    .setParameter("nick", nickname.toLowerCase())
                    .setParameter("password", password.toLowerCase())
                    .getSingleResult();

            return Optional.of(user);
        }catch(NoResultException | NonUniqueResultException e){
            return Optional.empty();
        }

    }

}
