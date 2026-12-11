package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import base.basePage;
import utils.ExcelUtils;

import java.util.Locale;

import static utils.ExcelUtils.getSheetData;

public class LoginTest extends baseTest{
    @DataProvider(name="loginData")
    public Object[][] provideLoginData(){
        String path="/Users/thulasisadhvichodapuneedi/IdeaProjects/veeva/AutomationCapStone/src/test/java/resources/testdata/TestData.xlsx";
        Object[][] allRowsAndCols = ExcelUtils.getSheetData(path, "Login");

        Object[][] filtered = new Object[allRowsAndCols.length][3]; // 3 columns needed by @Test

        for (int r = 0; r < allRowsAndCols.length; r++) {
            filtered[r][0] = allRowsAndCols[r][3]; // Column 2 -> username
            filtered[r][1] = allRowsAndCols[r][4]; // Column 3 -> password
            filtered[r][2] = allRowsAndCols[r][5]; // Column 4 -> expectedResult
        }

        return filtered;
    }

    @Test(dataProvider = "loginData")
    public void testValidLogin(String username,String password,String ExpectedResult){
        LoginPage loginpage=new LoginPage(driver);
        loginpage.setUsername(username);
        loginpage.setPassword(password);
        loginpage.clickLogin();
        String actualExpected = ExpectedResult.trim();
        if (actualExpected.toLowerCase().contains("products page is displayed")){
            Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html");
            System.out.println("product page is displayed");
        } else {
            String actualError = loginpage.getErrorMessage();
            System.out.println(actualError);
            Assert.assertTrue(
                    actualError.contains("Epic sadface:"),
                    "Expected an 'Epic sadface:' error for scenario '" + ExpectedResult + "', but got: " + actualError
            );
            // <-- Execution reaches right here if the assertion passed!
        }
    }
}
