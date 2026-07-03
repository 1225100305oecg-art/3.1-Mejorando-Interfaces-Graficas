package utng.gtid232;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PrimaryController {

    @FXML
    private void abrirDashboard() throws IOException {
        abrir("DashboardCloud.fxml");
    }

    @FXML
    private void abrirFootball() throws IOException {
        abrir("FootballApp.fxml");
    }

    @FXML
    private void abrirLlamada() throws IOException {
        abrir("Llamada.fxml");
    }

    @FXML
    private void abrirSpeak() throws IOException {
        abrir("Speak.fxml");
    }

    @FXML
    private void abrirVideoCall() throws IOException {
        abrir("VideoCall.fxml");
    }

    private void abrir(String archivo) throws IOException {

        FXMLLoader loader = new FXMLLoader(App.class.getResource(archivo));

        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.show();
    }
}