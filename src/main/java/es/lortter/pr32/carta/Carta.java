package es.lortter.pr32.carta;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.function.BiConsumer;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Carta extends StackPane {

    @FXML
    private VBox caraFrontal;

    @FXML
    private StackPane reverso;

    @FXML
    private Label labelNombre;

    @FXML
    private Label labelNivel;

    @FXML
    private Label labelCoste;

    @FXML
    private Label labelPotencia;

    @FXML
    private Label labelDescripcion;

    @FXML
    private ImageView imagenCarta;

    private final BooleanProperty seleccionada =
            new SimpleBooleanProperty(false);

    private final BooleanProperty desactivada =
            new SimpleBooleanProperty(false);

    private final StringProperty nombre =
            new SimpleStringProperty("Fuego");

    private final IntegerProperty nivel =
            new SimpleIntegerProperty(1);

    private final IntegerProperty costeEnergia =
            new SimpleIntegerProperty(1);

    private final IntegerProperty potencia =
            new SimpleIntegerProperty(5);

    private final StringProperty descripcion =
            new SimpleStringProperty("");

    private final StringProperty imagen =
            new SimpleStringProperty("");

    private final StringProperty colorReverso =
            new SimpleStringProperty("#173B70");

    private BiConsumer<Carta, Boolean> alSeleccionar;
    private BiConsumer<Carta, Boolean> alVoltear;
    private BiConsumer<Carta, Carta> alSoltar;

    public Carta() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("carta.fxml"));

        loader.setRoot(this);
        loader.setController(this);

        try {
            loader.load();
            configurarListeners();
            actualizarVista();
            setColorReverso(colorReverso.get());
            mostrarReverso();
            configurarEventos();

        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar la carta", e);
        }
    }

    private void actualizarVista() {
        labelNombre.setText(nombre.get());
        labelNivel.setText("Nivel " + nivel.get());
        labelCoste.setText("Energía: " + costeEnergia.get());
        labelPotencia.setText("Potencia: " + potencia.get());
        labelDescripcion.setText(descripcion.get());

        if (imagen.get() != null && !imagen.get().isEmpty()) {
            Image imagenCargada = new Image(
                    getClass().getResourceAsStream(imagen.get())
            );
            imagenCarta.setImage(imagenCargada);
        } else {
            imagenCarta.setImage(null);
        }
    }

    public void mostrarReverso() {
        caraFrontal.setVisible(false);
        reverso.setVisible(true);

        if (alVoltear != null) {
            alVoltear.accept(this, false);
        }
    }

    public void mostrarCaraFrontal() {
        caraFrontal.setVisible(true);
        reverso.setVisible(false);

        if (alVoltear != null) {
            alVoltear.accept(this, true);
        }
    }

    private void configurarEventos() {


        addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
            if (desactivada.get()) {
                return;
            }

            if (event.getClickCount() == 2) {
                if (reverso.isVisible()) {
                    mostrarCaraFrontal();
                } else {
                    mostrarReverso();
                }
            } else if (event.getClickCount() == 1) {
                setSeleccionada(!seleccionada.get());
            }
        });

        setOnDragDetected(event -> {

            if (!desactivada.get() && seleccionada.get()) {

                Dragboard dragboard = startDragAndDrop(TransferMode.MOVE);

                ClipboardContent contenido = new ClipboardContent();
                contenido.putString(nombre.get() + ";" + nivel.get());

                dragboard.setContent(contenido);
            }
        });

        setOnDragOver(event -> {

            Dragboard dragboard = event.getDragboard();

            if (dragboard.hasString() && !desactivada.get()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
        });

        setOnDragDropped(event -> {

            Dragboard dragboard = event.getDragboard();

            if (dragboard.hasString() && !desactivada.get()) {

                Object origen = event.getGestureSource();

                if (origen instanceof Carta cartaOrigen && alSoltar != null) {
                    alSoltar.accept(cartaOrigen, this);
                }

                event.setDropCompleted(true);

            } else {
                event.setDropCompleted(false);
            }

            event.consume();
        });
    }

    public String getNombre() {
        return nombre.get();
    }

    public void setNombre(String nombre) {
        this.nombre.set(nombre);
    }

    public StringProperty nombreProperty(){
        return nombre;
    }

    private void actualizarColor() {

        String color;

        switch (nombre.get().toLowerCase()) {
            case "fuego" -> color = "#F28C28";
            case "freeze" -> color = "#3498DB";
            case "rayo" -> color = "#F1C40F";
            case "rockin" -> color = "#C0392B";
            case "curación" -> color = "#E77AAE";
            case "escudo psi" -> color = "#8E44AD";
            default -> color = "#F2E6C9";
        }

        String borde = seleccionada.get() ? "#FFD700" : "#000000";

        caraFrontal.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-border-color: " + borde + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;"
        );
    }

    public int getNivel() {
        return nivel.get();
    }

    public void setNivel(int nivel) {
        if (nivel < 1 || nivel > 3) {
            throw new IllegalArgumentException("El nivel debe estar entre 1 y 3");
        }

        this.nivel.set(nivel);

    }

    public IntegerProperty nivelProperty(){
        return nivel;
    }

    public int getCosteEnergia() {
        return costeEnergia.get();
    }

    public void setCosteEnergia(int costeEnergia) {
        this.costeEnergia.set(costeEnergia);

    }

    public IntegerProperty costeEnergiaProperty(){
        return costeEnergia;
    }

    public int getPotencia() {
        return potencia.get();
    }

    public void setPotencia(int potencia) {
        this.potencia.set(potencia);

    }

    public IntegerProperty potenciaProperty(){
        return potencia;
    }

    public String getDescripcion() {
        return descripcion.get();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion.set(descripcion);

    }

    public StringProperty descripcionProperty(){
        return descripcion;
    }

    public String getImagen() {
        return imagen.get();
    }

    public void setImagen(String imagen) {
        this.imagen.set(imagen);

    }

    public StringProperty imagenProperty(){
        return imagen;
    }

    public String getColorReverso() {
        return colorReverso.get();
    }

    public void setColorReverso(String colorReverso) {
        this.colorReverso.set(colorReverso);

        reverso.setStyle(
                "-fx-border-color: #222222;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;" +
                        "-fx-background-color: " + colorReverso + ";"
        );
    }

    public StringProperty colorReversoProperty(){
        return colorReverso;
    }

    public void setSeleccionada(boolean seleccionada) {
        this.seleccionada.set(seleccionada);

        actualizarColor();

        String borde = seleccionada ? "#FFD700" : "#000000";

        reverso.setStyle(
                "-fx-background-color: " + colorReverso.get() + ";" +
                        "-fx-border-color: " + borde + ";" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;"
        );

        if (alSeleccionar != null) {
            alSeleccionar.accept(this, seleccionada);
        }
    }

    public boolean isSeleccionada() {
        return seleccionada.get();
    }

    public BooleanProperty seleccionadaProperty() {
        return seleccionada;
    }

    public void setDesactivada(boolean desactivada) {
        this.desactivada.set(desactivada);
        setOpacity(desactivada ? 0.5 : 1.0);
    }

    public boolean isDesactivada() {
        return desactivada.get();
    }

    public BooleanProperty desactivadaProperty() {
        return desactivada;
    }

    public void setAlSeleccionar(BiConsumer<Carta, Boolean> accion) {
        this.alSeleccionar = accion;
    }

    public void setAlVoltear(BiConsumer<Carta, Boolean> accion) {
        this.alVoltear = accion;
    }

    public void setAlSoltar(BiConsumer<Carta, Carta> accion) {
        this.alSoltar = accion;
    }

    private void configurarListeners() {

        nombre.addListener((observable, valorAnterior, valorNuevo) -> {
            actualizarVista();
            actualizarColor();
        });

        nivel.addListener((observable, valorAnterior, valorNuevo) -> actualizarVista());
        costeEnergia.addListener((observable, valorAnterior, valorNuevo) -> actualizarVista());
        potencia.addListener((observable, valorAnterior, valorNuevo) -> actualizarVista());
        descripcion.addListener((observable, valorAnterior, valorNuevo) -> actualizarVista());
        imagen.addListener((observable, valorAnterior, valorNuevo) -> actualizarVista());

        colorReverso.addListener((observable, valorAnterior, valorNuevo) ->
                setColorReverso(valorNuevo)
        );
    }


}
