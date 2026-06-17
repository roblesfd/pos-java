package org.fernandodev.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.fernandodev.model.User;
import org.fernandodev.service.UserService;

public class UserListController {
    @FXML
    private TableView<User> userTable;
    @FXML
    private TableColumn<User,String> nameColumn;
    @FXML
    private TableColumn<User,String> lastNameColumn;
    @FXML
    private TableColumn<User,String> roleColumn;
    @FXML
    private TableColumn<User,String> statusColumn;

    private UserService userService;

    public void setUserService(UserService userService){
        this.userService = userService;
    }

    @FXML
    public void initialize(){

        nameColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getName()
                )
        );

        lastNameColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getPaternalLastName() + " " +
                                data.getValue().getMaternalLastName()
                )
        );

        roleColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue()
                                .getRole()
                                .name()
                )
        );

        statusColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        Boolean.TRUE.equals(data.getValue()
                                .getActive())
                                ? "Activo"
                                : "Inactivo"
                )
        );
    }

    public void loadUsers(){
        userTable.getItems()
                .setAll(
                        userService.getAll()
                );
    }

    @FXML
    private void createUser(){

    }
}
