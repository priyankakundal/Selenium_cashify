package Page;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login extends BasePage {



    By login = By.xpath("//span[@class='inherit text-cta-text body4 py-1.5 px-4']"); //login button
    By phone = By.id("mobile-no");  // enter mobile
    By checkbox = By.xpath("//div[@class='flex justify-center items-center h-full aspect-square max-h-6 max-w-6 border-2 border-solid rounded-sm p-0.8 border-link flex-col']"); //checkbox
    By cont = By.xpath("//button[@class='flex flex-row justify-center items-center rounded-md bg-primary']"); //continue


    public Login(WebDriver driver){

        super(driver);
    }

    public void cashLogin(){

        driver.findElement(login).click();
    }

    public void cashPhone(String mobile){

    driver.findElement(phone).sendKeys(mobile);
    }


    public void cashCheck(){

        driver.findElement(checkbox).click();
    }



    public  void cashCont(){

        driver.findElement(cont).click();
    }

    public boolean isContinueButtonEnabled() {
        return driver.findElement(cont).isEnabled();
    }

}
