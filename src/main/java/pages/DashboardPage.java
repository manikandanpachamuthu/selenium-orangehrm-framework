package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    By adminTab = By.xpath("//span[text()='Admin']");
    By pimTab = By.xpath("//span[text()='PIM']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isDashboardDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
        return driver.findElement(dashboardHeader).isDisplayed();
    }

    public void goToAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminTab)).click();
    }

    public void goToPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimTab)).click();
    }
}
