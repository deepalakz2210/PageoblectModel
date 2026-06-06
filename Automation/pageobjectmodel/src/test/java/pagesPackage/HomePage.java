package pagesPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import basePackage.BaseClass;

public class HomePage extends BaseClass {

    public HomePage(ChromeDriver driver) {
        this.driver=driver;
    }

    public CreateLeadPage Homepage(){

    driver.findElement(By.linkText("Leads")).click();
    return new CreateLeadPage(driver);
    }

}
