package tests;
import org.testng.Assert; 
import org.testng.annotations.Test; 
import base.BaseTest; 
import utils.DriverFactory;  
import pages.DashboardPage; 
import pages.LoginPage;

import org.testng.annotations.DataProvider;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"Admin", "admin123"}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.login(username, password);

        DashboardPage dash = new DashboardPage(DriverFactory.getDriver());
        Assert.assertTrue(dash.isDashboardDisplayed());
    }
}
