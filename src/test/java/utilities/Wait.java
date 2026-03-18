package utilities;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Wait {

    public static void WaitForElementToBeClickable(WebDriver driver, String locatorType, String locatorValue, int seconds) {
        var wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));

        if (locatorType.equals("xpath")) {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locatorValue)));
        }
        if (locatorType.equals("id")) {
            wait.until(ExpectedConditions.elementToBeClickable(By.id(locatorValue)));
        }
    }

    public static void WaitForElementToBeVisible(WebDriver driver, String locatorType, String locatorValue, int seconds) {
        var wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));

        if (locatorType.equals("xpath")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locatorValue)));
        }
        if (locatorType.equals("id")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(locatorValue)));
        }
    }

}
