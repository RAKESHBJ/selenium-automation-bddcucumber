package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartsPage;

public class CartSteps {

    CartsPage cart;

    @When("User adds a product to the cart")
    public void user_adds_a_product_to_the_cart() {

        cart = new CartsPage();
        cart.addProductToCart();
    }

    @When("User opens the cart")
    public void user_opens_the_cart() {

        cart.openCart();
    }

    @Then("Product should be displayed in the cart")
    public void product_should_be_displayed_in_the_cart() {

        boolean productPresent = cart.isProductDisplayedInCart();

        Assert.assertTrue(productPresent, "Product is NOT present in cart");
    }
}