package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import edu.pe.cibertec.saucedemo.ui.InventoryPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class VerificarSesion {

    public static Performable navegaAlCarrito() {
        return Task.where("{0} navega al carrito",
                Click.on(Target.the("Cart icon").locatedBy(CarritoPage.CART_ICON))
        );
    }

    public static Performable navegaAlInventario() {
        return Task.where("{0} navega de regreso al inventario",
                Click.on(Target.the("Continue shopping").locatedBy("[data-test='continue-shopping']"))
        );
    }
}