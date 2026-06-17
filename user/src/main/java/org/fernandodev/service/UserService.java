package org.fernandodev.service;

import org.fernandodev.model.User;
import org.fernandodev.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User create(User user) {

        Optional<User> existing = repository.findByUsername(
                user.getUsername()
        );

        if (existing.isPresent()) {
            throw new IllegalArgumentException(
                "El nombre de usuario ya existe"
            );
        }

        return repository.save(user);
    }


    public User findById(UUID id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuario no encontrado"
                        )
                );
    }


    public User findByUsername(String username) {

        return repository.findByUsername(username)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuario no encontrado"
                        )
                );
    }


    public List<User> getAll() {
        return repository.getAll();
    }


    public User update(User user) {

        User existing = findById(user.getId());

        existing.setUsername(user.getUsername());
        //TODO: hashear password
        existing.setPasswordHash(user.getPasswordHash());
        existing.setName(user.getName());
        existing.setPaternalLastName(user.getPaternalLastName());
        existing.setMaternalLastName(user.getMaternalLastName());
        existing.setRole(user.getRole());

        return repository.save(existing);
    }

    public void changePassword(UUID userId, String curPwd, String newPwd){
       User user = repository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuario no encontrado"
                        )
                );
       //TODO: hashear curPwd
       if(!curPwd.equals(user.getPasswordHash())){
           throw new IllegalArgumentException(
                   "Contraseña actual incorrecta"
           );
       }

       // TODO hashear newPwd
       user.setPasswordHash(newPwd);
       repository.save(user);
    }


    public void deactivate(UUID id) {

        User user = findById(id);

        if (!user.getActive()) {
            throw new IllegalStateException(
                    "El usuario ya está desactivado"
            );
        }

        repository.deactivate(id);
    }


    public void activate(UUID id) {

        User user = findById(id);

        if (user.getActive()) {
            throw new IllegalStateException(
                    "El usuario ya está activo"
            );
        }

        user.setActive(true);

        repository.save(user);
    }
}
