package pagesPackage;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import basePackage.BaseClass;

public class WelcomePage extends BaseClass {

    public WelcomePage(ChromeDriver driver) {
        this.driver = driver;
    }

    public HomePage welcome(){

    driver.findElement(By.linkText("CRM/SFA")).click();
    return new HomePage(driver);
    }

}
