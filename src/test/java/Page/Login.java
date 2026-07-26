package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {


    WebDriver driver;
    By login = By.xpath("//span[@class='inherit text-cta-text body4 py-1.5 px-4']"); //login button
    By phone = By.id("mobile-no");  // enter mobile
    //By checkbox = By.xpath("(//div[@style='cursor: pointer;'])[1]"); //checkbox
    By cont = By.xpath("//button[@class='flex flex-row justify-center items-center rounded-md bg-primary']"); //continue


    public Login(WebDriver driver){

    this.driver=driver;
    }

    public void cashLogin(){

        driver.findElement(login).click();
    }

    public void cashPhone(String mobile){

    driver.findElement(phone).sendKeys(mobile);
    }

/*
    public void cashCheck(){

        driver.findElement(checkbox).click();
    }

 */

    public  void cashCont(){

        driver.findElement(cont).click();
    }

}
