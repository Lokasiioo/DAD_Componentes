package cuestionario;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ToggleGroup;

import botonpersonalizado.BotonPersonalizado;
import radiopersonalizado.RadioPersonalizado;
import checkboxpersonalizado.CheckBoxPersonalizado;
import togglepersonalizado.TogglePersonalizado;
import barraprogresopersonalizada.BarraProgresoPersonalizada;

public class CuestionarioController {

    @FXML private BarraProgresoPersonalizada progressBar;

    @FXML private RadioPersonalizado radioJava;
    @FXML private RadioPersonalizado radioPython;

    @FXML private CheckBoxPersonalizado checkButton;
    @FXML private CheckBoxPersonalizado checkConsole;

    @FXML private TogglePersonalizado confirmToggle;

    @FXML private BotonPersonalizado sendButton;

    private ToggleGroup grupoRadios;

    @FXML
    public void initialize() {

        // Agrupar radios
        grupoRadios = new ToggleGroup();
        radioJava.setToggleGroup(grupoRadios);
        radioPython.setToggleGroup(grupoRadios);

        // Progreso inicial
        progressBar.setProgress(0);

        // Actualizar progreso
        grupoRadios.selectedToggleProperty().addListener((o, a, b) -> actualizarProgreso());
        checkButton.selectedProperty().addListener((o, a, b) -> actualizarProgreso());
        confirmToggle.selectedProperty().addListener((o, a, b) -> actualizarProgreso());
    }

    private void actualizarProgreso() {
        double progreso = 0;

        if (grupoRadios.getSelectedToggle() != null) progreso += 0.4;
        if (checkButton.isSelected()) progreso += 0.3;
        if (confirmToggle.isSelected()) progreso += 0.3;

        progressBar.setProgress(progreso);
    }

    @FXML
    private void enviar() {

        if (!confirmToggle.isSelected()) {
            mostrarMensaje("Debes confirmar las respuestas");
            return;
        }

        String resultado = "Respuestas enviadas correctamente";

        if (radioJava.isSelected()) {
            resultado += "\nRespuesta correcta";
        } else {
            resultado += "\nRespuesta incorrecta";
        }

        mostrarMensaje(resultado);
    }

    private void mostrarMensaje(String texto) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Resultado");
        alert.setHeaderText(null);
        alert.setContentText(texto);
        alert.showAndWait();
    }
}
