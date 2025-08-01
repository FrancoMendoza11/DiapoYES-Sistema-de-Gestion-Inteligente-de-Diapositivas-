/**
 * 
 */
/**
 * 
 */
module GestionDeDiapositivas {
	requires javafx.graphics;
	requires javafx.fxml;
	requires javafx.controls;
	requires org.apache.poi.ooxml;
	opens ppttools to javafx.graphics, javafx.fxml;
	exports ppttools;

}