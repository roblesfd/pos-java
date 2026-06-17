package org.fernandodev;

import jakarta.persistence.EntityManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.fernandodev.config.JpaConfig;
import org.fernandodev.controller.ChangePasswordController;
import org.fernandodev.controller.UserFormController;
import org.fernandodev.infrastructure.persistence.UserRepositoryHib;
import org.fernandodev.repository.UserRepository;
import org.fernandodev.service.UserService;

import java.util.Objects;

public class MainApp extends Application {
    private EntityManager em;

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/ui/ChangerPasswordView.fxml")
        );


        Scene scene = new Scene(loader.load(), 400, 500);
        scene.getStylesheets().add(
                Objects.requireNonNull(getClass()
                                .getResource("/css/style.css"))
                        .toExternalForm()
        );

        em = JpaConfig.start().createEntityManager();

        UserRepository repository = new UserRepositoryHib(em);
        UserFormController controller = loader.getController();
        controller.setUserService(new UserService(repository));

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

