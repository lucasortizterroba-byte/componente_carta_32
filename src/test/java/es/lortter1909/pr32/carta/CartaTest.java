package es.lortter1909.pr32.carta;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.api.FxRobot;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ApplicationExtension.class)
class CartaTest {

    private Carta carta;

    @Start
    public void iniciar(Stage escenario) {
        carta = new Carta();

        StackPane raiz = new StackPane(carta);
        escenario.setScene(new Scene(raiz, 400, 500));
        escenario.show();

        raiz.applyCss();
        raiz.layout();
    }

    // Comprueba que el constructor inicializa correctamente los valores por defecto.
    @Test
    void constructorInicializaValoresCorrectamente() {

        assertEquals("Fuego", carta.getNombre());
        assertEquals(1, carta.getNivel());
        assertEquals(1, carta.getCosteEnergia());
        assertEquals(5, carta.getPotencia());
        assertEquals("", carta.getDescripcion());
        assertEquals("", carta.getImagen());
        assertEquals("#173B70", carta.getColorReverso());

        assertFalse(carta.isSeleccionada());
        assertFalse(carta.isDesactivada());
    }

    // Comprueba que la propiedad nombre es observable y detecta cambios.
    @Test
    void propiedadNombreEsObservable(FxRobot robot) {

        boolean[] cambioDetectado = {false};

        robot.interact(() -> {

            carta.nombreProperty().addListener(
                    (observable, valorAnterior, valorNuevo) -> {
                        cambioDetectado[0] = true;
                    }
            );

            carta.nombreProperty().set("Rayo");
        });

        assertEquals("Rayo", carta.getNombre());
        assertTrue(cambioDetectado[0]);
    }

    // Comprueba que cambiar el nombre actualiza el texto mostrado en la carta.
    @Test
    void cambiarNombreActualizaTextoEnPantalla(FxRobot robot) {

        robot.interact(() -> {
            carta.nombreProperty().set("Rayo");
        });

        Label etiqueta = robot.lookup("#labelNombre")
                .queryAs(Label.class);

        assertEquals("Rayo", etiqueta.getText());
    }

    // Comprueba que cambiar el nombre actualiza el color de la carta.
    @Test
    void cambiarNombreActualizaColorDeCarta(FxRobot robot) {

        robot.interact(() -> {
            carta.nombreProperty().set("Rayo");
        });

        VBox caraFrontal = robot.lookup("#caraFrontal")
                .queryAs(VBox.class);

        assertTrue(caraFrontal.getStyle().contains("#F1C40F"));
    }

    // Comprueba que un clic selecciona la carta.
    @Test
    void unClicSeleccionaLaCarta(FxRobot robot) {
        robot.interact(() -> carta.setSeleccionada(false));

        robot.interact(() -> carta.fireEvent(
                new javafx.scene.input.MouseEvent(
                        javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                        10, 10, 10, 10,
                        javafx.scene.input.MouseButton.PRIMARY,
                        1,
                        false, false, false, false,
                        true, false, false,
                        true, false, false,
                        null
                )
        ));

        assertTrue(carta.isSeleccionada());
    }

    // Comprueba que una carta desactivada no permite la selección.
    @Test
    void cartaDesactivadaNoPermiteSeleccion() {

        carta.setDesactivada(true);

        assertTrue(carta.isDesactivada());
        assertEquals(0.5, carta.getOpacity());
        assertFalse(carta.isSeleccionada());
    }

    // Comprueba que un doble clic muestra la cara frontal de la carta.
    @Test
    void dobleClicMuestraCaraFrontal(FxRobot robot) {

        robot.interact(() -> {
            carta.mostrarReverso();

            carta.fireEvent(new javafx.scene.input.MouseEvent(
                    javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                    10, 10, 10, 10,
                    javafx.scene.input.MouseButton.PRIMARY,
                    2,
                    false, false, false, false,
                    true, false, false,
                    true, false, false,
                    null
            ));
        });

        assertTrue(carta.lookup("#caraFrontal").isVisible());
        assertFalse(carta.lookup("#reverso").isVisible());
    }

    // Comprueba que una carta desactivada no permite seleccionar mediante un clic.
    @Test
    void cartaDesactivadaNoPermiteSeleccion(FxRobot robot) {

        robot.interact(() -> {
            carta.setDesactivada(true);

            carta.fireEvent(new javafx.scene.input.MouseEvent(
                    javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                    10, 10, 10, 10,
                    javafx.scene.input.MouseButton.PRIMARY,
                    1,
                    false, false, false, false,
                    true, false, false,
                    true, false, false,
                    null
            ));
        });

        assertFalse(carta.isSeleccionada());
    }
}


