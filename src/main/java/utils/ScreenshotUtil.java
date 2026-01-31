package utils;

import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    public static void capture(String testName) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            File src = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

            File dest = new File("reports/screenshots/" + testName + ".png");
            FileUtils.copyFile(src, dest);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}