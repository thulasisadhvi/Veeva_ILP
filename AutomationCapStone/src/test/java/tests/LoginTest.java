package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import base.basePage;
import utils.ExcelUtils;
import static utils.ExcelUtils.getSheetData;

public class LoginTest extends baseTest{
    @DataProvider(name="loginData")
    public Object[][] provideLoginData(){
        String path="/Users/thulasisadhvichodapuneedi/IdeaProjects/veeva/AutomationCapStone/src/test/java/resources/testdata/Untitled 2.xlsx";
        return getSheetData(path,"Login");
    }

    @Test(dataProvider = "loginData")
    public void testValidLogin(String username,String password,String scenario,String expectedUrl){
        LoginPage loginpage=new LoginPage(driver);
        loginpage.setUsername(username);
        loginpage.setPassword(password);
        loginpage.clickLogin();
        if ("valid".equalsIgnoreCase(scenario)) {
            Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        } else {
            String actualError = loginpage.getErrorMessage();
            System.out.println(actualError);
            Assert.assertTrue(
                    actualError.contains("Epic sadface:"),
                    "Expected an 'Epic sadface:' error for scenario '" + scenario + "', but got: " + actualError
            );
            // <-- Execution reaches right here if the assertion passed!
        }
    }
}
