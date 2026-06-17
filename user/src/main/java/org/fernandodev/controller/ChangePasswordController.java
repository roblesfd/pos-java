package org.fernandodev.controller;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.fernandodev.model.User;
import org.fernandodev.service.UserService;
import org.fernandodev.ui.AlertGenerator;

public class ChangePasswordController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField currentPasswordField;

    @FXML
    private PasswordField newPasswordField;

    private UserService userService;

    private User user;

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @FXML
    private void changePassword() {
        String username = usernameField.getText();
        String currentPassword = currentPasswordField.getText();
        String newPassword = newPasswordField.getText();

        try {
            user = userService.findByUsername(username);
        } catch (IllegalArgumentException e) {
            AlertGenerator.generateError(
                    "Operación fallida",
                    "No existe una cuenta asociada a ese nombre de usuario"
            );
            return;
        }

        if (!currentPassword.equals(user.getPasswordHash())) {
            String msg = "La contraseña actual no coincide";
            AlertGenerator.generateError("Operación fallida", msg);

            throw new IllegalArgumentException(msg);
        }

        if (currentPassword.equals(newPassword)) {
            String msg = "Debe ser una contraseña diferente";
            AlertGenerator.generateError("Operación fallida", msg);

            throw new IllegalArgumentException(msg);
        }

        userService.changePassword(
                user.getId(),
                currentPassword,
                newPassword
        );

        AlertGenerator.generateSuccessOperation("Operación exitosa", "Se ha cambiado la contraseña");

        usernameField.clear();
        currentPasswordField.clear();
        newPasswordField.clear();
        user = null;
    }
}
