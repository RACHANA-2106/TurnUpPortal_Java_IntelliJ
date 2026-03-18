package tests;

import org.testng.annotations.*;
import pages.*;
import utilities.CommonDriver;

public class TMTests extends CommonDriver {
    @BeforeTest
    public void SetUpSteps() throws InterruptedException {
        BaseTest bs = new BaseTest();
        bs.ClosePasswordManagerPopup();

        LoginPage lp = new LoginPage();
        lp.LoginActions(driver);


        HomePage hp = new HomePage();
        hp.UserLoginConfirm(driver);
        hp.NavigateToTMPage(driver);
    }

    @Test
    public void CreateTimeRecordTest() throws InterruptedException {
        TMPage tmp = new TMPage();
        tmp.CreateTimeRecord(driver);
    }

    @Test
    public void EditTimeRecordTest() throws InterruptedException {
        // Edit Time Record
        TMPage tmp = new TMPage();
        tmp.EditTimeRecord(driver, "Test-R1 Edited", "Sample Test-R1 desc Updated");
    }

    @Test
    public void DeleteTimeRecord() throws InterruptedException {
        TMPage tmp = new TMPage();
        tmp.DeleteTimeRecord(driver);
    }

    @AfterTest
    public void CloseTestRun() {
        driver.quit();
    }

}
