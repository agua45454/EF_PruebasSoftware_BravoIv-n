package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PerfilScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private PerfilScreen() {
    }

    // TODO verificar con Appium Inspector el resource-id real
    public static final Target BOTON_CERRAR_SESION =
            Target.the("botón cerrar sesión").located(By.id(PAQUETE + "btn_cerrar_sesion"));
}