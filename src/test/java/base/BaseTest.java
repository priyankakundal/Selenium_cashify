package base;

import com.aventstack.extentreports.ExtentReports;
import driver.DriverFactory;
import listeners.TestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import util.ExtentManager;

@Listeners(TestListener.class)
public class BaseTest {
    protected Logger logger= LogManager.getLogger(this.getClass());
    protected WebDriver driver;
    protected ExtentReports extent;

    @BeforeMethod
    public void setup(){
        extent= ExtentManager.getExtent();
        logger.info("Test started");
        driver= DriverFactory.initDriver();

    }

    @AfterMethod
    public void tearDown(){

        DriverFactory.quitDriver();
        logger.info("Test end");
        extent.flush();

    }
}
