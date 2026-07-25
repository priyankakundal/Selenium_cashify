import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;


public class Cashify_1 {

    public static void main(String [] args){

        //ChromeOptions options= new ChromeOptions();
        //options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver();


        driver.get("https://www.cashify.in/sell-old-mobile-phone");

       String header= driver.findElement(By.xpath("//h1[@data-testid='test-banner-title']")).getText();
        Assert.assertEquals(header,"Sell Old Mobile Phone for Instant Cash" , "String verification failed");


        WebElement element = driver.findElement(By.xpath("//section//input[@placeholder='Search your Mobile Phone to sell']"));

        Actions actions=new Actions(driver);
        actions.doubleClick(element).sendKeys("apple iphone 13 pro max").perform();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
       actions.moveToElement(element).click().sendKeys(Keys.ARROW_DOWN, Keys.ENTER).perform();  //to move to the dropdown option



        //to traverse through new window
        String window=driver.getWindowHandle();
        System.out.println(window);
        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
        driver.findElement(By.id("alert")).click();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));


        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        driver.findElement(By.id("prompt")).click();

        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        String textprompt =prompt.getText();
        System.out.println(textprompt);
        prompt.dismiss();

        //driver.switchTo().window(window);

//String winhandle = driver.getWindowHandle();
//driver.switchTo().window(window);
//driver.switchTo().window(winhandle);
// ment(By.xpath("(//div[@class='inherit subtitle5 text-inherit'])[1]")).click();
        //driver.findElement(By.xpath("//link[@href='/recycle_/_next/static/css/44c29708bf370b28.css']")).click();
//driver.close();
        System.out.println(header);

        Path screenshotDir = Paths.get("screenshots");
        try {
            Files.createDirectories(screenshotDir);

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), screenshotDir.resolve("page.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
