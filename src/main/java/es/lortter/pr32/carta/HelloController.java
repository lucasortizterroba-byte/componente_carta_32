
package es.lortter.pr32.carta;

import javafx.fxml.FXML;

public class HelloController {

    @FXML
    private Carta cartaActual;

    @FXML
    private Carta cartaSiguiente;

    @FXML
    public void initialize() {

        // =================================
        // CONFIGURAR CARTA DE FUEGO
        // =================================

        cartaActual.setNombre("Fuego");
        cartaActual.setNivel(2);
        cartaActual.setDesactivada(true);
        cartaActual.setCosteEnergia(2);
        cartaActual.setPotencia(10);
        cartaActual.setDescripcion("Prueba de carta de fuego.");
        cartaActual.setImagen(
                "/es/lortter/pr32/carta/Imagenes/fuego.png"
        );
        cartaActual.setColorReverso("#8B2500");


        // =================================
        // CONFIGURAR CARTA DE ESCUDO PSI
        // =================================

        cartaSiguiente.setNombre("Escudo psi");
        cartaSiguiente.setNivel(3);
        cartaSiguiente.setCosteEnergia(3);
        cartaSiguiente.setPotencia(15);
        cartaSiguiente.setDescripcion("Prueba de escudo psi.");
        cartaSiguiente.setImagen(
                "/es/lortter/pr32/carta/Imagenes/escudo.png"
        );
        cartaSiguiente.setColorReverso("#4A235A");


        // =================================
        // PROBAR SELECCIÓN
        // =================================

        cartaActual.setAlSeleccionar((carta, seleccionada) -> {

            if (seleccionada) {
                System.out.println(
                        "Seleccionada: " + carta.getNombre()
                );
            } else {
                System.out.println(
                        "Deseleccionada: " + carta.getNombre()
                );
            }
        });

        cartaSiguiente.setAlSeleccionar((carta, seleccionada) -> {

            System.out.println(
                    carta.getNombre() + " seleccionada: " + seleccionada
            );
        });


        // =================================
        // PROBAR GIRO
        // =================================

        cartaActual.setAlVoltear((carta, caraFrontal) -> {

            if (caraFrontal) {
                System.out.println("Fuego: mostrando cara frontal");
            } else {
                System.out.println("Fuego: mostrando reverso");
            }
        });

        cartaSiguiente.setAlVoltear((carta, caraFrontal) -> {

            System.out.println(
                    carta.getNombre() + " cara frontal: " + caraFrontal
            );
        });


        // =================================
        // PROBAR ARRASTRAR Y SOLTAR
        // =================================

        cartaActual.setAlSoltar((origen, destino) -> {

            System.out.println(
                    "Has soltado " + origen.getNombre()
                            + " sobre " + destino.getNombre()
            );
        });

        cartaSiguiente.setAlSoltar((origen, destino) -> {

            System.out.println(
                    "Has soltado " + origen.getNombre()
                            + " sobre " + destino.getNombre()
            );
        });


        // =================================
        // PROBAR DESACTIVACIÓN
        // =================================

        // Desactivación desactivada inicialmente:
        cartaSiguiente.setDesactivada(false);

        System.out.println("Cartas configuradas correctamente.");
    }
}
