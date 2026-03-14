package stepdefinitions;

import org.testng.Assert;

import config.ConfigReader;
import driver.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

    LoginPage login;

    @Given("User is on login page")
    public void user_is_on_login_page() {

        login = new LoginPage();
    }

    @When("User logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );
    }

    @Then("User should land on Product page")
    public void user_should_land_on_product_page() {

        String title = DriverManager.getDriver().getTitle();

        Assert.assertTrue(title.contains("Swag Labs"), "User is NOT on Product Page");
    }

    @Given("User is logged in")
    public void user_is_logged_in() {

        login = new LoginPage();

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );
    }
}