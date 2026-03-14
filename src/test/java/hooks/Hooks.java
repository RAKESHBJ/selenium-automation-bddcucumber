package hooks;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import config.ConfigReader;
import driver.DriverFactory;
import driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.LoggerUtils;

public class Hooks {

    Logger log = LoggerUtils.getLogger(Hooks.class);

    @Before
    public void setUp() {

        log.info("\n==================================================== Test Started =====================================================");

        WebDriver driver = DriverFactory.createDriver(
                ConfigReader.getProperty("browser")
        );

        DriverManager.setDriver(driver);

        DriverManager.getDriver().get(
                ConfigReader.getProperty("url")
        );

        log.info("Browser launched and URL opened");
    }

    @After
    public void tearDown() {

        DriverManager.quitDriver();

        log.info("Browser Closed");
        log.info("\n===================================================== Test Finished ===================================================");
    }
}