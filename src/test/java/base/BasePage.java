package base;

//import driver.DriverFactory;
import org.openqa.selenium.WebDriver;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;

public class BasePage {

    protected WebDriver driver;


    public BasePage(WebDriver driver){

        this.driver=driver;
    }
}
