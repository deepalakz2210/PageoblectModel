package basePackage;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import utils.ReadExcel;

public class BaseClass {
    public ChromeDriver driver;
    public String excelFileName;
    @BeforeMethod
    public void precondition(){
        ChromeOptions opt = new ChromeOptions();
		opt.addArguments("guest");
		driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.get("http://leaftaps.com/opentaps/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
    }
   @AfterMethod
    public void postcondition(){
        driver.close();
    }

    @DataProvider(name = "fetchdata")
    public String[][] sendData() throws IOException {

        return ReadExcel.readData(excelFileName);
    }


}
