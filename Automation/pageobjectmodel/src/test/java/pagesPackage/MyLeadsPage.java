package pagesPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import basePackage.BaseClass;

public class MyLeadsPage extends BaseClass {

    public MyLeadsPage(ChromeDriver driver) {
        this.driver = driver;
    }

    public MyLeadsPage company(String comp){
        driver.findElement(By.id("createLeadForm_companyName")).sendKeys(comp);
         return this;

    }
    public MyLeadsPage Fname(String fname){
        driver.findElement(By.id("createLeadForm_firstName")).sendKeys(fname);
        return this;

    }
    public MyLeadsPage Lastname(String Lname){
        driver.findElement(By.id("createLeadForm_lastName")).sendKeys(Lname);
        return this;

    }

    public ViewLeadPage Submit(){
        driver.findElement(By.name("submitButton")).click();
        return new ViewLeadPage(driver);

    }
		

}
