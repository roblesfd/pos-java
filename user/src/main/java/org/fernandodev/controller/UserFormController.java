package org.fernandodev.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.fernandodev.model.User;
import org.fernandodev.model.enums.UserRole;
import org.fernandodev.service.UserService;
import org.fernandodev.ui.AlertGenerator;

public class UserFormController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField paternalLastNameField;

    @FXML
    private TextField maternalLastNameField;

    @FXML
    private ComboBox<UserRole> roleComboBox;

    @FXML
    private CheckBox activeCheckBox;

    @FXML
    private PasswordField passwordField;

    private UserService userService;

    private User user;

    public UserFormController() {}

    @FXML
    public void initialize() {
        roleComboBox.getItems().setAll(UserRole.values());
    }

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public void setUser(User user) {
        this.user = user;

        usernameField.setText(user.getUsername());
        nameField.setText(user.getName());
        paternalLastNameField.setText(user.getPaternalLastName());
        maternalLastNameField.setText(user.getMaternalLastName());
        roleComboBox.setValue(user.getRole());
        activeCheckBox.setSelected(user.getActive());
    }

    @FXML
    private void save() {

        if (user == null) {
            user = new User();
        }

        if (usernameField.getText() == null
                || usernameField.getText().isBlank()
                || passwordField.getText() == null
                || passwordField.getText().isBlank()
                || nameField.getText() == null
                || nameField.getText().isBlank()
                || paternalLastNameField.getText() == null
                || paternalLastNameField.getText().isBlank()
                || roleComboBox.getValue() == null) {

            AlertGenerator.generateWarning(
                    "Campos incompletos",
                    "Complete todos los campos obligatorios.");

            return;
        }

        user.setUsername(usernameField.getText());
        user.setPasswordHash(passwordField.getText());
        user.setName(nameField.getText());
        user.setPaternalLastName(paternalLastNameField.getText());
        user.setMaternalLastName(maternalLastNameField.getText());
        user.setRole(roleComboBox.getValue());
        user.setActive(activeCheckBox.isSelected());

        userService.create(user);

        usernameField.clear();
        passwordField.clear();
        nameField.clear();
        paternalLastNameField.clear();
        maternalLastNameField.clear();
        roleComboBox.setValue(null);
        activeCheckBox.setSelected(false);

        AlertGenerator.generateSuccessOperation(
                "Operación exitosa",
                "Se ha guardado el usuario.");
    }
}
