package org.fernandodev.infrastructure.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import org.fernandodev.model.User;
import org.fernandodev.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class UserRepositoryHib implements UserRepository {

    private final EntityManager em;

    public UserRepositoryHib(EntityManager em) {
        this.em = em;
    }

    @Override
    public Optional<User> findById(UUID id) {
        User entity = em.find(
                User.class,
                id
        );

        return entity != null
                ? Optional.of(entity)
                : Optional.empty();    }

    @Override
    public Optional<User> findByUsername(String username) {

        try {
            User entity = em.createQuery(
                        "SELECT u FROM User u WHERE u.username = :username",
                        User.class
                    )
                    .setParameter("username", username)
                    .getSingleResult();

            return Optional.of(entity);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public User save(User user) {
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            if (user.getId() == null || em.find(User.class, user.getId()) == null) {
                em.persist(user);
            } else {
                user = em.merge(user);
            }
            tx.commit();
            return user;

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public List<User> getAll() {
        return em.createQuery(
                    "SELECT u FROM User u",
                    User.class
                )
                .getResultList()
                .stream()
                .toList();
    }

    @Override
    public void deactivate(UUID id) {
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            User entity = em.find(
                User.class,
                id
            );
            if (entity == null) {
                throw new IllegalArgumentException(
                    "Usuario no encontrado"
                );
            }
            entity.setActive(false);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }
}

