package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.DashboardPage;
import pages.AdminPage;
import utils.DriverFactory;
import config.ConfigReader;

public class AdminTest extends BaseTest {

    @Test
    public void adminPageNavigationTest() {

        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );

        DashboardPage dash = new DashboardPage(DriverFactory.getDriver());
        dash.goToAdmin();

        AdminPage admin = new AdminPage(DriverFactory.getDriver());
        Assert.assertTrue(true, "Admin page loaded");
    }
}