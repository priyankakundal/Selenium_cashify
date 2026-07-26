package base;

import driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BasePage {

    protected WebDriver driver;

    @BeforeMethod
    public void setup(){

        driver= DriverFactory.initDriver();

    }

    @AfterMethod
    public void tearDown(){

        DriverFactory.quitDriver();

    }
}
