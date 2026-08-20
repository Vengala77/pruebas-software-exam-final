package edu.pe.cibertec.ciberbank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class DesplazarLista implements Task {

    public static DesplazarLista hastaElFinal() {
        return Tasks.instrumented(DesplazarLista.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        AndroidDriver driver = (AndroidDriver) BrowseTheWeb.as(actor).getDriver();
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().resourceId(\"edu.pe.cibertec.ciberbank:id/lst_movimientos\"))" +
                        ".scrollToEnd(3);"
        ));
    }
}