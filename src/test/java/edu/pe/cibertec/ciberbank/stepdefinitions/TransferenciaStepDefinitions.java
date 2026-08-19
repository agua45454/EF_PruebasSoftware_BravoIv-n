package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.OcultarTeclado;
import edu.pe.cibertec.ciberbank.tasks.SeleccionarBeneficiario;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferenciaStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    // Único lugar donde se define este step en todo el proyecto (lo reutilizan
    // MovimientosStepDefinitions y PerfilStepDefinitions sin volver a declararlo).
    @Dado("que Jaime inició sesión con el usuario {string}")
    public void que_jaime_inicio_sesion_con_el_usuario(String usuario) {
        theActorCalled("Jaime").attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                Enter.theValue(usuario).into(LoginScreen.CAMPO_USUARIO),
                Enter.theValue(CLAVE).into(LoginScreen.CAMPO_CLAVE),
                OcultarTeclado.siEstaAbierto(),
                Click.on(LoginScreen.BOTON_INGRESAR)
        );
    }

    @Cuando("transfiere {double} al beneficiario {string}")
    public void transfiere_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                Click.on(DashboardScreen.BOTON_TRANSFERIR),
                WaitUntil.the(TransferenciaScreen.SPINNER_BENEFICIARIO, isVisible())
                        .forNoMoreThan(15).seconds(),
                SeleccionarBeneficiario.llamado(beneficiario),
                WaitUntil.the(TransferenciaScreen.CAMPO_MONTO, isVisible())
                        .forNoMoreThan(10).seconds(),
                Enter.theValue(String.format(java.util.Locale.US, "%.2f", monto)).into(TransferenciaScreen.CAMPO_MONTO),
                OcultarTeclado.siEstaAbierto(),
                WaitUntil.the(TransferenciaScreen.BOTON_TRANSFERIR, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(TransferenciaScreen.BOTON_TRANSFERIR)
        );
    }

    @Cuando("intenta transferir {double} al beneficiario {string}")
    public void intenta_transferir_al_beneficiario(double monto, String beneficiario) {
        transfiere_al_beneficiario(monto, beneficiario);
    }

    @Y("acepta el diálogo de confirmación")
    public void acepta_el_dialogo_de_confirmacion() {
        theActorInTheSpotlight().attemptsTo(Click.on(ConfirmacionScreen.BOTON_ACEPTAR));
    }

    @Entonces("debería ver un número de operación generado")
    public void deberia_ver_un_numero_de_operacion_generado() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(TransferenciaScreen.NUMERO_OPERACION).isDisplayed()
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void el_saldo_deberia_quedar_en(String saldoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(TransferenciaScreen.SALDO).hasText(saldoEsperado)
        );
    }
}