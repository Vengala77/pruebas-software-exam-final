package edu.pe.cibertec.ciberbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MovimientosScreen {
    public static final Target BTN_MOVIMIENTOS = Target.the("Botón ver movimientos")
            .located(By.id("edu.pe.cibertec.ciberbank:id/btn_movimientos"));

    public static final Target LST_MOVIMIENTOS = Target.the("Lista de movimientos")
            .located(By.id("edu.pe.cibertec.ciberbank:id/lst_movimientos"));

    public static final Target LBL_CONTADOR = Target.the("Contador de movimientos")
            .located(By.id("edu.pe.cibertec.ciberbank:id/lbl_contador"));
}