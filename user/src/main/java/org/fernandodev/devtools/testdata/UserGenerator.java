package org.fernandodev.devtools.testdata;

import javafx.collections.FXCollections;
import org.fernandodev.model.User;
import org.fernandodev.model.enums.UserRole;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class UserGenerator {

    private UserGenerator() {}

    public static User create(int n) {

        User user = new User();

        user.setId(UUID.randomUUID());
        user.setUsername("user" + n);
        user.setPasswordHash("hash");
        user.setName("Juan");
        user.setPaternalLastName("Toledo");
        user.setMaternalLastName("Suárez");
        user.setRole(UserRole.CAJERO);
        user.setActive(true);

        return user;
    }

    public static List<User> createUsers(int max){
    return IntStream.rangeClosed(1, max)
            .mapToObj(UserGenerator::create)
            .collect(Collectors.toCollection(
                    FXCollections::observableArrayList
            ));
    }
}
