package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class DesplazarLista implements Task {

    public static DesplazarLista hastaElFinal() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // scrollForward() hace UN solo paso de scroll (dispara la carga de la
        // siguiente página de 15). scrollToEnd() se pasaba hasta el final absoluto
        // de la lista de un solo golpe, saltándose el checkpoint intermedio.
        BrowseTheWeb.as(actor).getDriver().findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().resourceId(\"edu.pe.cibertec.ciberbank:id/lst_movimientos\"))"
                                + ".setAsVerticalList().scrollForward()"
                )
        );
    }
}