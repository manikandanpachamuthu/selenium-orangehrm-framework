package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PIMPage {

    WebDriver driver;
    WebDriverWait wait;

    
    By addEmployeeBtn = By.xpath("//button[contains(@class,'oxd-button--secondary') and normalize-space()='Add']");

    By firstNameField = By.name("firstName");
    By lastNameField = By.name("lastName");
    By saveBtn = By.xpath("//button[@type='submit']");

    public PIMPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void addEmployee(String fName, String lName){
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(fName);
        driver.findElement(lastNameField).sendKeys(lName);
        driver.findElement(saveBtn).click();
    }
}
