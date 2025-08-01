package ppttools;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.sl.usermodel.*;
import org.apache.poi.xslf.usermodel.*;

public class GestorPresentaciones {
    private List<Presentacion> presentaciones;
    private Map<String, List<ResultadoBusqueda>> indiceInvertido;

    public GestorPresentaciones() {
        presentaciones = new ArrayList<>();
        indiceInvertido = new HashMap<>();
    }

    public void cargarPresentacion(String rutaArchivo) {
        try (FileInputStream fis = new FileInputStream(new File(rutaArchivo))) {
            XMLSlideShow ppt = new XMLSlideShow(fis);
            Presentacion nuevaPresentacion = new Presentacion(rutaArchivo, ppt);
            
            // Procesar cada diapositiva
            for (XSLFSlide slide : ppt.getSlides()) {
                Diapositiva nuevaDiapositiva = new Diapositiva(slide.getSlideNumber());
                
                // Extraer texto de la diapositiva
                for (XSLFShape shape : slide.getShapes()) {
                    if (shape instanceof XSLFTextShape) {
                        XSLFTextShape textShape = (XSLFTextShape) shape;
                        String texto = textShape.getText();
                        nuevaDiapositiva.agregarTexto(texto);
                        
                        // Indexar palabras
                        indexarTexto(texto, nuevaPresentacion, nuevaDiapositiva);
                    }
                }
                
                nuevaPresentacion.agregarDiapositiva(nuevaDiapositiva);
            }
            
            presentaciones.add(nuevaPresentacion);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void indexarTexto(String texto, Presentacion presentacion, Diapositiva diapositiva) {
        // Tokenizar el texto y limpiar palabras
        String[] palabras = texto.toLowerCase().split("\\W+");
        
        for (String palabra : palabras) {
            if (palabra.length() > 2) { // Ignorar palabras muy cortas
                ResultadoBusqueda resultado = new ResultadoBusqueda(
                    presentacion, diapositiva, texto
                );
                
                indiceInvertido.computeIfAbsent(palabra, k -> new ArrayList<>()).add(resultado);
            }
        }
    }

    public List<ResultadoBusqueda> buscar(String palabra) {
        return indiceInvertido.getOrDefault(palabra.toLowerCase(), Collections.emptyList());
    }

    public List<Presentacion> listarPresentaciones() {
        return presentaciones;
    }

    // Clases auxiliares
    class Presentacion {
        String nombreArchivo;
        XMLSlideShow ppt;
        List<Diapositiva> diapositivas;

        public Presentacion(String nombreArchivo, XMLSlideShow ppt) {
            this.nombreArchivo = nombreArchivo;
            this.ppt = ppt;
            this.diapositivas = new ArrayList<>();
        }

        public void agregarDiapositiva(Diapositiva diapositiva) {
            diapositivas.add(diapositiva);
        }
    }

    class Diapositiva {
        int numero;
        String textoCompleto;

        public Diapositiva(int numero) {
            this.numero = numero;
            this.textoCompleto = "";
        }

        public void agregarTexto(String texto) {
            this.textoCompleto += texto + "\n";
        }
    }

    class ResultadoBusqueda {
        Presentacion presentacion;
        Diapositiva diapositiva;
        String textoEncontrado;

        public ResultadoBusqueda(Presentacion presentacion, Diapositiva diapositiva, String textoEncontrado) {
            this.presentacion = presentacion;
            this.diapositiva = diapositiva;
            this.textoEncontrado = textoEncontrado;
        }
    }
}