package org.fernandodev.ui;

import javafx.scene.control.Alert;

public class AlertGenerator {

    public static void generateSuccessOperation(String... values) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Información");

        a.setHeaderText(values.length > 0
                ? values[0]
                : "Operación completada");

        a.setContentText(values.length > 1
                ? values[1]
                : "Los datos se guardaron correctamente.");

        a.showAndWait();
    }

    public static void generateError(String... values) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Error");

        a.setHeaderText(values.length > 0
                        ? values[0]
                        : "Operación fallida");

        a.setContentText(values.length > 1
                        ? values[1]
                        : "Ocurrió un error al realizar la operación.");
        a.showAndWait();
    }

    public static void generateConfirmation(String... values) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle("Confirmación");

        a.setHeaderText(values.length > 0
                ? values[0]
                : "Confirmar operación");

        a.setContentText(values.length > 1
                ? values[1]
                : "¿Estás seguro que quieres continuar con la operación.");

        a.showAndWait();
    }

    public static void generateWarning(String... values) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setTitle("Advertencia");

        a.setHeaderText(values.length > 0
                ? values[0]
                : "Atención");

        a.setContentText(values.length > 1
                ? values[1]
                : "Se requiere su revisión antes de continuar.");

        a.showAndWait();
    }
}
