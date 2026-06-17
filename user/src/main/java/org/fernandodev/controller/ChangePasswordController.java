package org.fernandodev.controller;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import org.fernandodev.model.User;
import org.fernandodev.service.UserService;

public class ChangePasswordController {

    @FXML
    private PasswordField currentPasswordField;

    @FXML
    private PasswordField newPasswordField;

    @FXML
    private PasswordField confirmPasswordField;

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
        String currentPassword = currentPasswordField.getText();
        String newPassword = newPasswordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (!newPassword.equals(confirmPassword)) {
            throw new IllegalArgumentException(
                    "Las contraseñas no coinciden"
            );
        }

        userService.changePassword(
                user.getId(),
                currentPassword,
                newPassword
        );

        currentPasswordField.clear();
        newPasswordField.clear();
        confirmPasswordField.clear();
    }
}
