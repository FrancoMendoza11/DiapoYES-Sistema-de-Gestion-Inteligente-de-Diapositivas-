package ppttools;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
    	
        try {
            // Carga segura del FXML
            URL fxmlUrl = getClass().getResource("/home/franco-mendoza/eclipse-workspace/GestionDeDiapositivas/src/ppttools/interfaz.fxml");
            if (fxmlUrl == null) {
                throw new IOException("No se pudo encontrar el archivo FXML");
            }
            
            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();
            
            primaryStage.setTitle("Gestor de Presentaciones PPTX");
            primaryStage.setScene(new Scene(root, 900, 600));
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(500);
            primaryStage.show();
            
        } catch (IOException e) {
            System.err.println("Error al cargar el FXML:");
            e.printStackTrace();
            showErrorDialog("Error crítico", "No se pudo cargar la interfaz gráfica");
        } catch (Exception e) {
            System.err.println("Error inesperado:");
            e.printStackTrace();
            showErrorDialog("Error inesperado", e.getMessage());
        }
    }
    
    private void showErrorDialog(String title, String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
            javafx.scene.control.Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}