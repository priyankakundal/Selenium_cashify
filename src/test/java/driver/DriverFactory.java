package driver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DriverFactory {

   public static WebDriver driver;
   public static final Logger logger = LogManager.getLogger(DriverFactory.class);
   public  static WebDriver initDriver(){
       logger.info("launching chrome");
       driver = new ChromeDriver();

       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       logger.info("browser launched");
       return  driver;

   }

   public static WebDriver getDriver(){

       return driver;

   }

   public static void quitDriver(){

       if(driver!=null){
           driver.quit();

       }

   }
}
