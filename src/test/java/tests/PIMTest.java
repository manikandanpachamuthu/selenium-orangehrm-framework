package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PIMPage;
import utils.DriverFactory;
import config.ConfigReader;

public class PIMTest extends BaseTest {

    @Test
    public void addEmployeeTest() {

        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );

        DashboardPage dash = new DashboardPage(DriverFactory.getDriver());
        dash.goToPIM();

        PIMPage pim = new PIMPage(DriverFactory.getDriver());
        pim.addEmployee("Mani", "Kandan");
    }
}