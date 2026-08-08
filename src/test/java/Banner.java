import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;

public class Banner {

    public static void main(String[] args){


        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.cashify.in/");

        WebElement androidButton =driver.findElement(By.xpath("//img[contains(@src,'google-play')]"));
        Actions actions= new Actions(driver);
        actions.scrollToElement(androidButton).perform();
        androidButton.click();
        System.out.println(driver.getCurrentUrl());

        driver.navigate().back();
        WebElement appleButton =driver.findElement(By.xpath("//img[contains(@src,'apple-store')]"));
        actions.scrollToElement(appleButton).perform();
        appleButton.click();
        System.out.println(driver.getCurrentUrl());

    }

}
