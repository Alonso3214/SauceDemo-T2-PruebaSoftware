package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class AgregarAlCarrito {

    public static Performable product(String productName) {
        String locator = switch (productName) {
            case "Sauce Labs Backpack" -> CarritoPage.ADD_TO_CART_BACKPACK;
            case "Sauce Labs Bike Light" -> CarritoPage.ADD_TO_CART_BIKE_LIGHT;
            default -> throw new IllegalArgumentException("No se reconocio el producto: " + productName);
        };

        return Task.where("{0} agrega al carrito '" + productName + "'",
                Click.on(Target.the("Add to cart " + productName).locatedBy(locator))
        );
    }
}