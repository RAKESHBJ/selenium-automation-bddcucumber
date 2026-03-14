package utils;

import driver.DriverManager;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

import java.io.File;

public class ScreenshotUtils {

    public static String captureScreenshot(String testName) {

        try {

        	 WebDriver driver = DriverManager.getDriver();

        	    TakesScreenshot ts = (TakesScreenshot) driver;

        	    File src = ts.getScreenshotAs(OutputType.FILE);

        	    String path = "screenshots/" + testName + ".png";

        	    File dest = new File(path);

        	    FileUtils.copyFile(src, dest);

        	    return path;
        	}
        
        catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}