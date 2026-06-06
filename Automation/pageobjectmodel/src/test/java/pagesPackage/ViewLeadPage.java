package pagesPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import basePackage.BaseClass;

public class ViewLeadPage extends BaseClass {
    public ViewLeadPage(ChromeDriver driver) {
        this.driver = driver;
    }

    public ViewLeadPage verifyLeads(){
        String text = driver.findElement(By.id("viewLead_firstName_sp")).getText();
    if (text.contains("Deepa")) {
        System.out.println("Lead is created");
    }else{
        System.out.println("lead is not created");
    }
    return this;
    }

}
