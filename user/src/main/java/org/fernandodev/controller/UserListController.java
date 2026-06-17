package org.fernandodev.controller;

import jakarta.persistence.EntityManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.fernandodev.config.ConfigController;
import org.fernandodev.devtools.testdata.UserGenerator;
import org.fernandodev.model.User;
import org.fernandodev.service.UserService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class UserListController {

    private final ObservableList<User> users =
            FXCollections.observableArrayList();

    private EntityManager em;

    @FXML
    private TableView<User> userTable;

    @FXML
    private TableColumn<User, String> idColumn;

    @FXML
    private TextField searchField;

    @FXML
    private TableColumn<User,String> usernameColumn;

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
        // Listeners
        searchField.textProperty().addListener(
                (obs, oldValue, newValue) -> search(newValue)
        );

        // Columns
        idColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getId().toString().substring(0,8).concat("...")
                )
        );

        usernameColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getUsername()
                )
        );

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
        List<User> result = userService.getAll();

        userTable.getItems()
                .setAll(result);
        users.addAll(result);
    }

    public void loadUsersWithTestData(int max){
        List<User> genList =  UserGenerator.createUsers(max);

        userTable.getItems()
                 .setAll(genList);
        users.addAll(genList);
    }

    @FXML
    private void search(String keyword){

        if (keyword == null || keyword.isBlank()) {
            userTable.setItems(users);
            return;
        }

        String search = keyword.toLowerCase();

        userTable.setItems(
            users.stream()
                .filter(u ->
                    u.getUsername().toLowerCase().contains(search)
                        || u.getName().toLowerCase().contains(search)
                        || u.getPaternalLastName().toLowerCase().contains(search)
                        || u.getMaternalLastName().toLowerCase().contains(search)
                )
                .collect(Collectors.toCollection(
                        FXCollections::observableArrayList
                ))
        );
    }

    @FXML
    private void createUser() throws IOException {
        FXMLLoader loader = ConfigController.createFXMLLoader("UserFormView");
        Parent root = loader.load();

        ConfigController.configUserFormController(em, loader);

        userTable.getScene().setRoot(root);
    }
}
