package es.lortter.pr32.carta;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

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

    // Comprueba los valores iniciales del constructor.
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

        assertFalse(carta.lookup("#caraFrontal").isVisible());
        assertTrue(carta.lookup("#reverso").isVisible());
    }

    // Comprueba que las propiedades permiten modificar los valores.
    @Test
    void propiedadesPermitenModificarValores(FxRobot robot) {
        robot.interact(() -> {
            carta.nombreProperty().set("Rayo");
            carta.nivelProperty().set(2);
            carta.costeEnergiaProperty().set(3);
            carta.potenciaProperty().set(10);
            carta.descripcionProperty().set("Carta eléctrica");
            carta.imagenProperty().set("Imagenes/rayo.png");
            carta.colorReversoProperty().set("#000000");
        });

        assertEquals("Rayo", carta.getNombre());
        assertEquals(2, carta.getNivel());
        assertEquals(3, carta.getCosteEnergia());
        assertEquals(10, carta.getPotencia());
        assertEquals("Carta eléctrica", carta.getDescripcion());
        assertEquals("Imagenes/rayo.png", carta.getImagen());
        assertEquals("#000000", carta.getColorReverso());
    }

    // Comprueba que la propiedad nombre es observable.
    @Test
    void propiedadNombreEsObservable(FxRobot robot) {
        AtomicBoolean cambioDetectado = new AtomicBoolean(false);

        robot.interact(() -> {
            carta.nombreProperty().addListener(
                    (observable, anterior, nuevo) ->
                            cambioDetectado.set(true)
            );

            carta.setNombre("Rayo");
        });

        assertTrue(cambioDetectado.get());
        assertEquals("Rayo", carta.getNombre());
    }

    // Comprueba que cambiar el nombre actualiza el texto de la carta.
    @Test
    void cambiarNombreActualizaTextoEnPantalla(FxRobot robot) {
        robot.interact(() -> carta.setNombre("Rayo"));

        Label etiqueta = robot.lookup("#labelNombre").queryAs(Label.class);

        assertEquals("Rayo", etiqueta.getText());
    }

    // Comprueba que cambiar el nombre actualiza el color.
    @Test
    void cambiarNombreActualizaColorDeCarta(FxRobot robot) {
        robot.interact(() -> carta.setNombre("Rayo"));

        VBox caraFrontal = robot.lookup("#caraFrontal").queryAs(VBox.class);

        assertTrue(caraFrontal.getStyle().contains("#F1C40F"));
    }

    @Test
    void unClicSeleccionaLaCarta() {
        carta.setSeleccionada(false);

        javafx.scene.input.MouseEvent clic = new javafx.scene.input.MouseEvent(
                javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                10, 10, 10, 10,
                javafx.scene.input.MouseButton.PRIMARY,
                1,
                false, false, false, false,
                true, false, false,
                true, false, true,
                null
        );

        carta.fireEvent(clic);

        assertTrue(carta.isSeleccionada(),
                "La carta debería seleccionarse después de un clic");
    }


    // Comprueba que un doble clic real muestra el anverso.
    @Test
    void dobleClicMuestraCaraFrontal(FxRobot robot) {
        robot.doubleClickOn(carta);

        assertTrue(carta.lookup("#caraFrontal").isVisible());
        assertFalse(carta.lookup("#reverso").isVisible());
    }

    // Comprueba que una carta desactivada no permite seleccionarse.
    @Test
    void cartaDesactivadaNoPermiteSeleccion(FxRobot robot) {
        robot.interact(() -> carta.setDesactivada(true));

        robot.clickOn(carta);

        assertTrue(carta.isDesactivada());
        assertEquals(0.5, carta.getOpacity());
        assertFalse(carta.isSeleccionada());
    }

    // Comprueba que el callback de selección funciona.
    @Test
    void eventoSeleccionNotificaElCambio(FxRobot robot) {
        AtomicReference<Boolean> resultado = new AtomicReference<>();

        robot.interact(() -> {
            carta.setAlSeleccionar((origen, seleccionada) ->
                    resultado.set(seleccionada)
            );

            carta.setSeleccionada(true);
        });

        assertEquals(Boolean.TRUE, resultado.get());
    }

    // Comprueba que el callback de volteo funciona.
    @Test
    void eventoVoltearNotificaElCambio(FxRobot robot) {
        AtomicReference<Boolean> resultado = new AtomicReference<>();

        robot.interact(() -> {
            carta.setAlVoltear((origen, frontal) ->
                    resultado.set(frontal)
            );

            carta.mostrarCaraFrontal();
        });

        assertEquals(Boolean.TRUE, resultado.get());
    }

    // Comprueba que no se permite establecer un nivel fuera del rango.
    @Test
    void nivelFueraDeRangoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> carta.setNivel(4));
    }
}


