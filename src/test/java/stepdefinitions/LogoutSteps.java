package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LogoutPage;

public class LogoutSteps {

    LogoutPage logout;

    @When("User logs out from the application")
    public void user_logs_out_from_the_application() {

        logout = new LogoutPage();
        logout.logout();
    }

    @Then("User should be redirected to login page")
    public void user_should_be_redirected_to_login_page() {

        String title = logout.getLoginPageTitle();

        Assert.assertTrue(title.contains("Swag Labs"), "User not redirected to login page");
    }
}