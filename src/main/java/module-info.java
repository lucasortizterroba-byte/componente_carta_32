module es.lortter1909.pr32 {
    requires javafx.controls;
    requires javafx.fxml;

    opens es.lortter1909.pr32.carta to javafx.fxml;
    exports es.lortter1909.pr32.carta;
}