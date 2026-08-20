package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.AceptarConfirmacion;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.tasks.RealizarTransferencia;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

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

    @Dado("que {word} inició sesión con el usuario {string}")
    public void queInicioSesionConElUsuario(
            String actor,
            String usuario) {

        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, CLAVE)
        );
    }

    @Cuando("transfiere {double} al beneficiario {string}")
    public void transfiereAlBeneficiario(
            double monto,
            String beneficiario) {

        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.de(
                        monto,
                        beneficiario
                )
        );
    }

    @Cuando("intenta transferir {double} al beneficiario {string}")
    public void intentaTransferirAlBeneficiario(
            double monto,
            String beneficiario) {

        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.de(
                        monto,
                        beneficiario
                )
        );
    }

    @Y("acepta el diálogo de confirmación")
    public void aceptaElDialogoDeConfirmacion() {

        theActorInTheSpotlight().attemptsTo(
                AceptarConfirmacion.delDialogo()
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberiaVerUnNumeroDeOperacionGenerado() {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        TransferenciaScreen.NUMERO_OPERACION
                ).isDisplayed()
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void elSaldoDeberiaQuedarEn(String saldo) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        TransferenciaScreen.SALDO_ACTUALIZADO
                ).text().isEqualTo(saldo)
        );
    }
}