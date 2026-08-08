package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.EliminarDelCarrito;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;

import static org.assertj.core.api.Assertions.assertThat;

public class CarritoStepDefinitions {

    @And("she adds the product {string} to the cart")
    public void sheAddsTheProductToTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.product(productName)
        );
    }

    @And("she removes the product {string} from the cart")
    public void sheRemovesTheProductFromTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarDelCarrito.product(productName)
        );
    }

    @Then("the cart icon should display {string}")
    public void theCartIconShouldDisplay(String expectedCount) {
        var page = BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage();
        String actualCount = page.locator(CarritoPage.CART_BADGE).textContent().trim();
        assertThat(actualCount).isEqualTo(expectedCount);
    }

    @And("the cart should contain {string} and {string}")
    public void theCartShouldContain(String product1, String product2) {
        var page = BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage();
        page.locator(CarritoPage.CART_ICON).click();
        String cartContent = page.locator(CarritoPage.CART_ITEM_NAME).allTextContents().toString();
        assertThat(cartContent).contains(product1);
        assertThat(cartContent).contains(product2);
    }

    @And("the cart should only contain {string}")
    public void theCartShouldOnlyContain(String productName) {
        var page = BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage();
        String cartContent = page.locator(CarritoPage.CART_ITEM_NAME).allTextContents().toString();
        assertThat(cartContent).contains(productName);
        assertThat(cartContent).doesNotContain("Sauce Labs Backpack");
    }

}