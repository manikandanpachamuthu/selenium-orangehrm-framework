package utils;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.support.ui.ExpectedConditions; 
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {

    
public static void waitForVisible(WebDriver driver, WebElement element) {
    new WebDriverWait(driver, Duration.ofSeconds(15))
            .until(ExpectedConditions.visibilityOf(element));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));



WebElement addButton = wait.until(
    ExpectedConditions.elementToBeClickable(
        By.xpath("//button[normalize-space()='Add']")));

addButton.click();


  wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("dashboard")));




    

    // 1️⃣ Ensure we are on PIM page
    wait.until(ExpectedConditions.urlContains("pim"));

    // OR page header (very reliable)
    wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//h6[text()='PIM']")
    ));

    // 2️⃣ Now locate Add button dynamically
    WebElement addBtn = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class,'oxd-button--secondary')]")
            )
    );

    addBtn.click();
}


}



