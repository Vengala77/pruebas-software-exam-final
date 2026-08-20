package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.DesplazarLista;
import edu.pe.cibertec.ciberbank.userinterfaces.MovimientosScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class MovimientosStepDefinitions {

    @Cuando("abre la pantalla de movimientos")
    public void abreLaPantallaDeMovimientos() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(MovimientosScreen.BTN_MOVIMIENTOS)
        );
    }

    @Entonces("debería ver el contador {string}")
    public void deberiaVerElContador(String textoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MovimientosScreen.LBL_CONTADOR).text().isEqualTo(textoEsperado)
        );
    }

    @Cuando("desplaza la lista hasta el final")
    public void desplazaLaListaHastaElFinal() {
        theActorInTheSpotlight().attemptsTo(
                DesplazarLista.hastaElFinal()
        );
    }
}