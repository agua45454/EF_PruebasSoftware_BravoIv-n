package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators del dashboard. */
public class DashboardScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private DashboardScreen() {
    }

    public static final Target SALUDO =
            Target.the("saludo de bienvenida").located(By.id(PAQUETE + "lbl_bienvenida"));

    public static final Target SALDO_PRINCIPAL =
            Target.the("saldo de la cuenta principal").located(By.id(PAQUETE + "lbl_saldo_principal"));

    public static final Target CUENTA_PRINCIPAL =
            Target.the("cuenta principal").located(By.id(PAQUETE + "lbl_cuenta_principal"));

    public static final Target BOTON_MENU =
            Target.the("botón del menú lateral").located(By.id(PAQUETE + "btn_menu"));

    // Verificado con Appium Inspector: acceso rápido "Movimientos" en el dashboard.
    public static final Target BOTON_MOVIMIENTOS =
            Target.the("acceso rápido movimientos").located(By.id(PAQUETE + "btn_movimientos"));

    // Inferido por el mismo patrón confirmado (btn_movimientos, btn_servicios):
    // acceso rápido "Transferir" en el dashboard. Si falla, verifica el id real
    // con Appium Inspector igual que hicimos con los otros.
    public static final Target BOTON_TRANSFERIR =
            Target.the("acceso rápido transferir").located(By.id(PAQUETE + "btn_transferir"));
}