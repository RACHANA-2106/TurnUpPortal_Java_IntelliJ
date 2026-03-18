package pages;

import org.openqa.selenium.*;
import org.testng.Assert;
import utilities.Wait;

public class TMPage {
    public void CreateTimeRecord(WebDriver driver) throws InterruptedException {
        WebElement createNew = driver.findElement(By.xpath("//*[@id=\"container\"]/p/a"));
        createNew.click();

        WebElement typeCodeDropdown = driver.findElement(By.xpath("//*[@id=\"TimeMaterialEditForm\"]/div/div[1]/div/span[1]/span/span[2]/span"));
        typeCodeDropdown.click();

        Wait.WaitForElementToBeClickable(driver, "xpath", "//*[@id=\"TypeCode_listbox\"]/li[2]", 2);

        WebElement timeOption = driver.findElement(By.xpath("//*[@id=\"TypeCode_listbox\"]/li[2]"));
        timeOption.click();

        WebElement codeTextbox = driver.findElement(By.id("Code"));
        codeTextbox.sendKeys("Test-R1");

        WebElement description = driver.findElement(By.id("Description"));
        description.sendKeys("Sample test description R1");

        WebElement priceclick = driver.findElement(By.xpath("//*[@id=\"TimeMaterialEditForm\"]/div/div[4]/div[1]/span[1]/span[1]/input[1]"));
        priceclick.click();

        WebElement price = driver.findElement(By.id("Price"));
        price.sendKeys("100");

        WebElement save = driver.findElement(By.id("SaveButton"));
        save.click();
        Thread.sleep(8000);
        Wait.WaitForElementToBeClickable(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[4]/a[4]/span[1]", 3);

        WebElement lastPaginationButton = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[4]/a[4]/span[1]"));
        lastPaginationButton.click();

        WebElement newRecord = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[3]/table[1]/tbody[1]/tr[last()]/td[1]"));

        Assert.assertEquals(newRecord.getText(), "Test-R1","Time record has not been created.");

    }

    public void EditTimeRecord(WebDriver driver, String code, String description) throws InterruptedException {
        Thread.sleep(8000);
        Wait.WaitForElementToBeClickable(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[4]/a[4]/span[1]", 5);

        WebElement lastPaginationButton = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[4]/a[4]/span[1]"));
        lastPaginationButton.click();

        Wait.WaitForElementToBeVisible(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[3]/table/tbody/tr[last()]/td[5]/a[1]", 3);

        WebElement editButton = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[3]/table/tbody/tr[last()]/td[5]/a[1]"));
        editButton.click();

        WebElement codeTextbox = driver.findElement(By.id("Code"));
        codeTextbox.clear();
        codeTextbox.sendKeys(code);

        WebElement descriptionText = driver.findElement(By.id("Description"));
        descriptionText.clear();
        descriptionText.sendKeys(description);

        WebElement priceClick = driver.findElement(By.xpath("//*[@id=\"TimeMaterialEditForm\"]/div/div[4]/div[1]/span[1]/span[1]/input[1]"));
        priceClick.click();

        WebElement priceValue = driver.findElement(By.id("Price"));
        priceValue.clear();
        //priceValue.sendKeys(price);

        WebElement save = driver.findElement(By.id("SaveButton"));
        save.click();

        Thread.sleep(8000);
        Wait.WaitForElementToBeClickable(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[4]/a[4]/span[1]", 3);

        WebElement lastPaginationButton2 = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[4]/a[4]/span[1]"));
        lastPaginationButton2.click();

        Wait.WaitForElementToBeVisible(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[3]/table[1]/tbody[1]/tr[last()]/td[1]", 3);

        WebElement editedRecord = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[3]/table[1]/tbody[1]/tr[last()]/td[1]"));

        Assert.assertEquals(editedRecord.getText(), code,"Time record has not been edited.");

    }

    public void DeleteTimeRecord(WebDriver driver) throws InterruptedException {
        Thread.sleep(8000);
        Wait.WaitForElementToBeClickable(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[4]/a[4]/span", 3);

        WebElement lastPageButton3 = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[4]/a[4]/span"));
        lastPageButton3.click();

        Wait.WaitForElementToBeVisible(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[3]/table/tbody/tr[last()]/td[5]/a[2]", 3);

        WebElement deleteButton = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[3]/table/tbody/tr[last()]/td[5]/a[2]"));
        deleteButton.click();

        Thread.sleep(3500);

        driver.switchTo().alert().accept();

        Thread.sleep(3000);

        driver.navigate().refresh();
        Thread.sleep(8000);

        Wait.WaitForElementToBeVisible(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[4]/a[4]/span", 3);

        WebElement lastPageButton4 = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[4]/a[4]/span"));
        lastPageButton4.click();

        Wait.WaitForElementToBeVisible(driver, "xpath", "//*[@id=\"tmsGrid\"]/div[3]/table/tbody/tr[last()]/td[1]", 3);

        WebElement deletedCode = driver.findElement(By.xpath("//*[@id=\"tmsGrid\"]/div[3]/table/tbody/tr[last()]/td[1]"));

        Assert.assertNotEquals(deletedCode.getText(), "Test-R1 Edited","Time record has not been deleted.");

    }
}
