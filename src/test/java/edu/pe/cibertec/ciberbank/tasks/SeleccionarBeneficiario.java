package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarBeneficiario implements Task {

    private final String nombreBeneficiario;

    private SeleccionarBeneficiario(String nombreBeneficiario) {
        this.nombreBeneficiario = nombreBeneficiario;
    }

    public static SeleccionarBeneficiario llamado(String nombreBeneficiario) {
        return new SeleccionarBeneficiario(nombreBeneficiario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TransferenciaScreen.SPINNER_BENEFICIARIO),
                WaitUntil.the(TransferenciaScreen.opcionDelDesplegable(nombreBeneficiario), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(TransferenciaScreen.opcionDelDesplegable(nombreBeneficiario))
        );
    }
}