package org.fernandodev.config;

import jakarta.persistence.EntityManager;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.fernandodev.controller.ChangePasswordController;
import org.fernandodev.controller.UserFormController;
import org.fernandodev.controller.UserListController;
import org.fernandodev.infrastructure.persistence.UserRepositoryHib;
import org.fernandodev.repository.UserRepository;
import org.fernandodev.service.UserService;

import java.io.IOException;

public class ConfigController {

    public static FXMLLoader createFXMLLoader(String view) {
        return new FXMLLoader(ConfigController.class.getResource("/view/"+view+".fxml"));
    }

    public static Parent setParentNode(Class clase, String view) throws IOException {
        Parent root = FXMLLoader.load(
                clase.getResource("/view/" + view + ".fxml")
        );

        return root;
    }

    public static void configUserFormController(EntityManager em, FXMLLoader loader) {
        em = JpaConfig.start().createEntityManager();

        UserRepository repository = new UserRepositoryHib(em);
        UserFormController controller = loader.getController();
        controller.setUserService(new UserService(repository));
    }

    public static void configChangePasswordController(EntityManager em, FXMLLoader loader){
        em = JpaConfig.start().createEntityManager();

        UserRepository repository = new UserRepositoryHib(em);
        ChangePasswordController controller = loader.getController();
        controller.setUserService(new UserService(repository));
    }

    public static void configUserListController(EntityManager em, FXMLLoader loader) {
        em = JpaConfig.start().createEntityManager();

        UserRepository repository = new UserRepositoryHib(em);
        UserListController controller = loader.getController();
        controller.setUserService(new UserService(repository));
        controller.loadUsersWithTestData(20);
    }
}
