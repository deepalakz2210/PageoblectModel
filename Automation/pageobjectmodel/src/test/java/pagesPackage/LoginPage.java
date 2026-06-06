package pagesPackage;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import basePackage.BaseClass;

public class LoginPage extends BaseClass {

    public LoginPage(ChromeDriver driver){
        this.driver = driver;

    }

    public LoginPage Enter_Username(){
    driver.findElement(By.id("username")).sendKeys("DemoCSR");
    return this;
    }

    public LoginPage Enter_password(){
        driver.findElement(By.id("password")).sendKeys("crmsfa");
        return this;
    }

    public WelcomePage Clicksubmit(){
        driver.findElement(By.className("decorativeSubmit")).click();
        return new WelcomePage(driver);
    }

	

    
    }
	
	
