package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.DesplazarLista;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class MovimientosStepDefinitions {

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    // No repitas aquí el step "Dado que Jaime inició sesión..."; ya está en
    // TransferenciaStepDefinitions y Cucumber lo encuentra igual.

    // Verificado con Appium Inspector: el acceso a movimientos es el botón
    // btn_movimientos del dashboard (tarjeta "Movimientos").
    @Cuando("abre la pantalla de movimientos")
    public void abre_la_pantalla_de_movimientos() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(DashboardScreen.BOTON_MOVIMIENTOS),
                Ensure.that(MovimientosScreen.LISTA_MOVIMIENTOS).isDisplayed()
        );
    }

    @Entonces("debería ver el contador {string}")
    public void deberia_ver_el_contador(String contadorEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MovimientosScreen.CONTADOR).hasText(contadorEsperado)
        );
    }

    @Cuando("desplaza la lista hasta el final")
    public void desplaza_la_lista_hasta_el_final() {
        theActorInTheSpotlight().attemptsTo(DesplazarLista.hastaElFinal());
    }
}