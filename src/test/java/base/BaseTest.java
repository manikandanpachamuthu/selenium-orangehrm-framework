package base;

import org.testng.annotations.AfterMethod; 
import org.testng.annotations.BeforeMethod;

import org.testng.ITestResult;
import utils.DriverFactory;
import config.ConfigReader;
import utils.ScreenshotUtil;


public class BaseTest {
    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver(ConfigReader.get("browser"));
        DriverFactory.getDriver().get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.capture(result.getName());
        }
        DriverFactory.quitDriver();
    }
}
