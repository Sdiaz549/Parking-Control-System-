package gui.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AdminDashboardController {

    @FXML
    private void abrirOperarios(ActionEvent event) {
        abrirVentana("/gui/views/operarios.fxml", "Gestión de Operarios");
    }

    @FXML
    private void abrirReportes(ActionEvent event) {
        abrirVentana("/gui/views/reportes.fxml", "Reportes del Sistema");
    }

    @FXML
    private void abrirHistorial(ActionEvent event) {
        abrirVentana("/gui/views/historial.fxml", "Historial de Vehículos");
    }

    @FXML
    private void handleCerrarSesion(ActionEvent event) {
        // Cierra la ventana actual
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    private void abrirVentana(String ruta, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ ERROR cargando ventana: " + ruta);
        }
    }
}
