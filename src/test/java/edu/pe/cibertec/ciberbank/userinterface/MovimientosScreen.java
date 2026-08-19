package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MovimientosScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private MovimientosScreen() {
    }

    public static final Target LISTA_MOVIMIENTOS =
            Target.the("lista de movimientos").located(By.id(PAQUETE + "lst_movimientos"));

    // Verificado con Appium Inspector: el resource-id real es lbl_total_movimientos
    // (no txt_contador como se había adivinado).
    public static final Target CONTADOR =
            Target.the("contador de movimientos").located(By.id(PAQUETE + "lbl_total_movimientos"));
}