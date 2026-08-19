package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Pantalla "Confirmar operación" que se muestra tras pulsar Continuar en la
 * Transferencia. Verificado con Appium Inspector: NO es un diálogo nativo de
 * Android (AlertDialog) como asumía el enunciado — es una pantalla propia de
 * la app con sus propios botones.
 */
public class ConfirmacionScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ConfirmacionScreen() {
    }

    // El enunciado del examen especifica explícitamente que es un diálogo NATIVO
    // de Android (AlertDialog), con android:id/button1 = Aceptar y
    // android:id/button2 = Cancelar. No usa el paquete de la app.
    public static final Target BOTON_ACEPTAR =
            Target.the("botón Aceptar (diálogo nativo)").located(By.id("android:id/button1"));

    public static final Target BOTON_CANCELAR =
            Target.the("botón Cancelar (diálogo nativo)").located(By.id("android:id/button2"));
}