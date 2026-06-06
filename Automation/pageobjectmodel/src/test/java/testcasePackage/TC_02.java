package testcasePackage;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagesPackage.LoginPage;


public class TC_02 extends BaseClass {
    @BeforeTest
    public void setData() {
        excelFileName = "CreateLead";
    }

    @Test(dataProvider = "fetchdata")
    public void createlead(String cname, String fname, String lname){
        LoginPage lp = new LoginPage(driver);
        lp.Enter_Username().Enter_password().Clicksubmit().welcome().Homepage().Createlead().company(cname).Fname(fname).Lastname(lname).Submit().verifyLeads();

    }

}
