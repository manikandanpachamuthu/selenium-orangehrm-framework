package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.DriverFactory;
import config.ConfigReader;

public class ParallelTest extends BaseTest {

    @Test
    public void parallelLoginTest() {

        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );
    }
}