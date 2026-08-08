package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;

import static org.assertj.core.api.Assertions.assertThat;

public class VerificarResumen {

    public static Performable showsItemTotal(String expectedTotal) {
        return Task.where("{0} Verifica que el resumen muestre el total '" + expectedTotal + "'",
                actor -> {
                    var page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
                    String actualTotal = page.locator(CheckoutPage.ITEM_TOTAL).textContent().trim();
                    assertThat(actualTotal).contains(expectedTotal);
                }
        );
    }
}