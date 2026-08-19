package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferenciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    // Confirmado con el volcado XML real del Appium Inspector: spn_beneficiario es
    // el Spinner (contenedor clickeable) real, con id propio y único. El id
    // lbl_spinner_seleccion visto antes es solo el TextView interno con el texto
    // seleccionado — no hace falta (ni conviene) usarlo para el click.
    public static final Target SPINNER_BENEFICIARIO =
            Target.the("spinner de beneficiario").located(By.id(PAQUETE + "spn_beneficiario"));

    // TODO verificar con Appium Inspector
    public static final Target CAMPO_MONTO =
            Target.the("campo de monto").located(By.id(PAQUETE + "inp_monto"));

    // Verificado con Appium Inspector: el botón real dice "Continuar" (id btn_continuar),
    // no "btn_transferir" como se había adivinado.
    public static final Target BOTON_TRANSFERIR =
            Target.the("botón transferir (Continuar)").located(By.id(PAQUETE + "btn_continuar"));

    // Verificado con Appium Inspector: el id real es lbl_numero_operacion (no
    // txt_numero_operacion), en la pantalla "Constancia" que aparece tras Confirmar.
    public static final Target NUMERO_OPERACION =
            Target.the("número de operación generado").located(By.id(PAQUETE + "lbl_numero_operacion"));

    // Verificado con Appium Inspector: el id real es lbl_saldo_actualizado (no
    // lbl_saldo_principal), también en la pantalla "Constancia".
    public static final Target SALDO =
            Target.the("saldo tras la transferencia").located(By.id(PAQUETE + "lbl_saldo_actualizado"));

    // TODO verificar con Appium Inspector
    public static final Target ERROR_TRANSFERENCIA =
            Target.the("mensaje de error de transferencia").located(By.id(PAQUETE + "err_transferencia"));

    public static Target opcionDelDesplegable(String beneficiario) {
        return Target.the("beneficiario: " + beneficiario)
                .located(By.xpath("//*[contains(@text, '" + beneficiario + "')]"));
    }
}