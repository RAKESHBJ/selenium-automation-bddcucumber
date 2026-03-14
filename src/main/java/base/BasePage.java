package base;

import org.openqa.selenium.WebDriver;

import driver.DriverManager;

public class BasePage {

    protected WebDriver driver;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
   }
}