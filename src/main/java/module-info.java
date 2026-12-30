module es.lortter.pr32 {
    requires javafx.controls;
    requires javafx.fxml;

    opens es.lortter.pr32.carta to javafx.fxml;
    exports es.lortter.pr32.carta;
}