package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Banner {

    public static void main(String[] args){


        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.cashify.in/");


         WebElement android=driver.findElement(By.xpath("//img[contains(@src,'google-play')]"));
        Actions actions= new Actions(driver);
        actions.scrollToElement(android).perform();
        android.click();
        System.out.println(driver.getCurrentUrl());

        driver.navigate().back();
        WebElement apple=driver.findElement(By.xpath("//img[contains(@src,'apple-store')]"));
        actions.scrollToElement(apple).perform();
        apple.click();
        System.out.println(driver.getCurrentUrl());


        //get window handle and get the link of that new window




    }

}
