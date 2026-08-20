package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.userinterfaces.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterfaces.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterfaces.PerfilScreen;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PerfilStepDefinitions {

    @Cuando("cierra la sesión desde el perfil")
    public void cierraLaSesionDesdeElPerfil() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(PerfilScreen.BTN_CERRAR_SESION)
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.BTN_INGRESAR).isDisplayed()
        );
    }

    @Cuando("presiona el botón atrás del sistema")
    public void presionaElBotonAtrasDelSistema() {
        AndroidDriver driver = (AndroidDriver) BrowseTheWeb.as(theActorInTheSpotlight()).getDriver();
        driver.navigate().back();
    }

    @Entonces("permanece en la pantalla de login sin ingresar al dashboard")
    public void permaneceEnLaPantallaDeLoginSinIngresarAlDashboard() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.BTN_INGRESAR).isDisplayed(),
                Ensure.that(DashboardScreen.LBL_BIENVENIDA).isNotDisplayed()
        );
    }
}