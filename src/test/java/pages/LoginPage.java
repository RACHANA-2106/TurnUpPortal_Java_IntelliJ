package pages;

import org.openqa.selenium.*;

public class LoginPage {

    public void LoginActions(WebDriver driver) throws InterruptedException {

        driver.navigate().to("http://horse.industryconnect.io");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.id("UserName")).sendKeys("hari");
        driver.findElement(By.id("Password")).sendKeys("123123");

        driver.findElement(By.xpath("//input[@value='Log in']")).click();

    }
}
