package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PerfilStepDefinitions {

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    // Tampoco repitas aquí "Dado que Jaime inició sesión...": ya vive en
    // TransferenciaStepDefinitions.

    @Cuando("pulsa el botón de cerrar sesión")
    public void pulsa_el_boton_de_cerrar_sesion() {
        theActorInTheSpotlight().attemptsTo(
                // El botón de cerrar sesión vive en el menú/perfil, no en el
                // Dashboard directamente. Hay que abrir el menú primero.
                Click.on(DashboardScreen.BOTON_MENU),
                WaitUntil.the(PerfilScreen.BOTON_CERRAR_SESION, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(PerfilScreen.BOTON_CERRAR_SESION)
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberia_regresar_a_la_pantalla_de_login() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.CAMPO_USUARIO).isDisplayed()
        );
    }

    @Y("presiona el botón atrás del sistema")
    public void presiona_el_boton_atras_del_sistema() {
        BrowseTheWeb.as(theActorInTheSpotlight()).getDriver().navigate().back();
    }

    @Entonces("no debería reingresar al dashboard")
    public void no_deberia_reingresar_al_dashboard() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.CAMPO_USUARIO).isDisplayed()
        );
    }
}