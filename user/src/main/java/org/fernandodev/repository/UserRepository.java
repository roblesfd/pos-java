package org.fernandodev.repository;

import org.fernandodev.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Optional<User> findById(UUID id);
    Optional<User> findByUsername(String username);
    User save(User user);
    List<User> getAll();
    void deactivate(UUID id);
}

