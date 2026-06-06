package pagesPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import basePackage.BaseClass;

public class CreateLeadPage extends BaseClass {

    public CreateLeadPage(ChromeDriver driver) {
        this.driver=driver;
    }

    public MyLeadsPage Createlead(){
        driver.findElement(By.linkText("Create Lead")).click();
        return new MyLeadsPage(driver);
    }

}
