package pages;

import org.openqa.selenium.*;

import utilities.Wait;

public class HomePage {

    public void UserLoginConfirm(WebDriver driver) {

        WebElement actualText = driver.findElement(By.xpath("//*[@id=\"logoutForm\"]/ul/li/a"));
        if (actualText.getText().equals("Hello hari!")) {
            System.out.println("User logged in Successfully!");
        } else {
            System.out.println("User login failed.");
        }
    }

    private By clickOnAdminTab = By.xpath("/html/body/div[3]/div/div/ul/li[5]/a/span");
    WebElement adminTab;

    public void NavigateToTMPage(WebDriver driver) {
        //Navigate to TM page
        adminTab = driver.findElement(clickOnAdminTab);
        adminTab.click();

        Wait.WaitForElementToBeClickable(driver, "xpath", "/html/body/div[3]/div/div/ul/li[5]/ul/li[3]/a", 3);

        WebElement timeAndMaterialOption = driver.findElement(By.xpath("/html/body/div[3]/div/div/ul/li[5]/ul/li[3]/a"));
        timeAndMaterialOption.click();
    }

    public void NavigateToEmployeesPage(WebDriver driver) {
        // Navigate to Employees Page
        adminTab = driver.findElement(clickOnAdminTab);
        adminTab.click();

        Wait.WaitForElementToBeClickable(driver, "xpath", "/html/body/div[3]/div/div/ul/li[5]/ul/li[3]/a", 3);

        WebElement employeesOption = driver.findElement(By.xpath("/html/body/div[3]/div/div/ul/li[5]/ul/li[2]/a"));
        employeesOption.click();
    }
}
