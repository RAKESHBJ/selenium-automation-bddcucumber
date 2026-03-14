package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CheckoutPage;

public class CheckoutSteps {

    CheckoutPage checkout;

    @When("User clicks checkout")
    public void user_clicks_checkout() {

        checkout = new CheckoutPage();
        checkout.clickCheckout();
    }

    @When("User enters checkout information")
    public void user_enters_checkout_information() {

        checkout.enterCheckoutInformation(
                "Rakesh",
                "B J",
                "562123"
        );
    }

    @When("User clicks continue")
    public void user_clicks_continue() {

        checkout.clickContinue();
    }

    @When("User finishes the order")
    public void user_finishes_the_order() {

        checkout.finishOrder();
    }

    @Then("Order should be placed successfully")
    public void order_should_be_placed_successfully() {

        String actualMessage = checkout.getConfirmationMessage();
        String expectedMessage = "Thank you for your order!";

        Assert.assertEquals(actualMessage, expectedMessage, "Order confirmation failed");
    }
}