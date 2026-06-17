package org.fernandodev;

import jakarta.persistence.EntityManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.fernandodev.config.ConfigController;
import org.fernandodev.config.JpaConfig;

import java.util.Objects;

public class MainApp extends Application {
    private EntityManager em;

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = ConfigController.createFXMLLoader("UserListView");

        Scene scene = new Scene(loader.load(), 400, 500);
        scene.getStylesheets().add(
                Objects.requireNonNull(getClass()
                                .getResource("/css/style.css"))
                        .toExternalForm()
        );

        // ConfigController.configUserFormController(em, loader);
        //ConfigController.configChangePasswordController(em, loader);
        ConfigController.configUserListController(em, loader);

        stage.setScene(scene);
        stage.show();
    }


    @Override
    public void stop() throws Exception {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }

    public static void main(String[] args) {
        if (!JpaConfig.testConnection()) {
            throw new RuntimeException("No se pudo conectar a la base de datos");
        }

       launch(args);
    }
}

