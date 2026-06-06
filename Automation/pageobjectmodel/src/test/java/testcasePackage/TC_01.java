package testcasePackage;
import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagesPackage.LoginPage;

public class TC_01 extends BaseClass {

    @Test
    public void runLD(){
       LoginPage lp = new LoginPage(driver);
       lp.Enter_Username().Enter_password().Clicksubmit();

    }

}
