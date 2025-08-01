package ppttools;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import java.io.File;
import java.util.List;

public class InterfazController {
    private GestorPresentaciones gestor = new GestorPresentaciones();

    @FXML private ListView<String> listPresentaciones;
    @FXML private ListView<String> listDiapositivas;
    @FXML private TextArea txtContenido;
    @FXML private TextField txtBusqueda;
    @FXML private Button btnBuscar;
    @FXML private ProgressBar progressBar;

    @FXML
    private void cargarPresentacion() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar presentación");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("PowerPoint", "*.pptx", "*.ppt")
        );
        
        File archivo = fileChooser.showOpenDialog(null);
        if (archivo != null) {
            gestor.cargarPresentacion(archivo.getAbsolutePath());
            actualizarListaPresentaciones();
            mostrarMensaje("Presentación cargada: " + archivo.getName());
        }
    }

    @FXML
    private void buscarTexto() {
        String palabra = txtBusqueda.getText().trim();
        if (!palabra.isEmpty()) {
            List<GestorPresentaciones.ResultadoBusqueda> resultados = gestor.buscar(palabra);
            
            if (resultados.isEmpty()) {
                mostrarMensaje("No se encontraron coincidencias para: " + palabra);
            } else {
                listDiapositivas.getItems().clear();
                resultados.forEach(r -> {
                    String item = String.format("Diapositiva %d - %s", 
                        r.diapositiva.numero, 
                        r.presentacion.nombreArchivo);
                    listDiapositivas.getItems().add(item);
                });
            }
        }
    }

    @FXML
    private void mostrarContenidoDiapositiva() {
        String seleccionado = listDiapositivas.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            // Implementar lógica para mostrar el contenido
        }
    }

    private void actualizarListaPresentaciones() {
        listPresentaciones.getItems().clear();
        gestor.listarPresentaciones().forEach(p -> 
            listPresentaciones.getItems().add(p.nombreArchivo));
    }

    private void mostrarMensaje(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}