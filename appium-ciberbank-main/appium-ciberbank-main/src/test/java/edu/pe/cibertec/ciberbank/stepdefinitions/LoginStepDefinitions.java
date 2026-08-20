package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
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

public class LoginStepDefinitions {

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} está en la pantalla de login")
    public void que_esta_en_la_pantalla_de_login(String actor) {
        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre()
        );
    }

    @Cuando("ingresa el usuario {string} y la contraseña {string}")
    public void ingresa_el_usuario_y_la_contrasena(
            String usuario,
            String clave) {

        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.con(usuario, clave)
        );
    }

    @Entonces("debería ver el saludo {string}")
    public void deberia_ver_el_saludo(String saludo) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        DashboardScreen.SALUDO
                ).text().isEqualTo(saludo)
        );
    }

    @Y("el saldo mostrado debería ser {string}")
    public void el_saldo_mostrado_deberia_ser(String saldo) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        DashboardScreen.SALDO_PRINCIPAL
                ).text().isEqualTo(saldo)
        );
    }

    @Entonces("debería ver el mensaje de error {string}")
    public void deberia_ver_el_mensaje_de_error(String mensaje) {

        if ("El usuario es obligatorio".equals(mensaje)) {

            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(
                            LoginScreen.ERROR_USUARIO
                    ).text().isEqualTo(mensaje)
            );

        } else if (
                "Saldo insuficiente".equals(mensaje)
        ) {

            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(
                            TransferenciaScreen.ERROR_SALDO_INSUFICIENTE
                    ).text().isEqualTo(mensaje)
            );

        } else if (
                "Excede el límite de S/ 3,000.00 por operación"
                        .equals(mensaje)
        ) {

            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(
                            TransferenciaScreen.ERROR_LIMITE
                    ).text().isEqualTo(mensaje)
            );

        } else {

            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(
                            LoginScreen.ERROR_LOGIN
                    ).text().isEqualTo(mensaje)
            );
        }
    }
}