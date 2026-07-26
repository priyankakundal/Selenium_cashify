import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import Page.Login;

import java.time.Duration;

public class CashifyLogin {

    public static void main(String[] args){

        WebDriver driver= new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.cashify.in/");




        WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(3));

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='inherit text-cta-text body4 py-1.5 px-4']")));



        Login login= new Login(driver);
       /* login.cashLogin();
        login.cashPhone("9900786767");
        //login.cashCheck();
        login.cashCont();

*/





        driver.findElement(By.xpath("//span[@class='inherit text-cta-text body4 py-1.5 px-4']")).click();
        login.cashPhone("9900786767");

        // driver.findElement(By.id("mobile-no")).sendKeys("9879089780");
        driver.findElement(By.xpath("//div[@class='flex justify-center items-center h-full aspect-square max-h-6 max-w-6 border-2 border-solid rounded-sm p-0.8 border-link flex-col']")).click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        

        driver.findElement(By.xpath("//div[@class='flex justify-center items-center h-full aspect-square max-h-6 max-w-6 border-2 border-solid rounded-sm p-0.8 border-link flex-col']")).click();
        driver.findElement(By.xpath("//button[@class='flex flex-row justify-center items-center rounded-md bg-primary']")).click();




                /*login page for phonr number
        //implicit wait on top of page
        //expected condition- button available or not
        create a separate branch


                 */
    }
}
