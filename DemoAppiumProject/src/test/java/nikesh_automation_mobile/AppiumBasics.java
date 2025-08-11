package nikesh_automation_mobile;

import java.net.MalformedURLException;
import java.time.Duration;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages_locator.Locators;
import static org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated;


public class AppiumBasics extends BaseTest {
    private static final Logger logger = LogManager.getLogger(AppiumBasics.class);


    @Test
    public void first_test_case() throws InterruptedException {
        logger.info("Test Case Execution Started..");
        Allure.step("Wait for 'Get Started' button to be visible");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        //Skipping Initial intilization process
        WebElement ele_started = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.GET_STARTED));
        Assert.assertTrue(ele_started.isDisplayed(), "Get started field not visible");
        clickElement(Locators.GET_STARTED);
        logger.info("Skipping initials elements..");
        for (int i = 0; i < 6; i++) {
            clickElement(Locators.SKIP_ELEMENT);
            Thread.sleep(2000);
        }
        clickElement(Locators.CONTINUE_BTN);
        Assert.assertEquals(getText(Locators.TITLE_BAR),"Taskito");
        logger.info("Landed on Correct Page..");
        scrollUntilVisible(driver, Locators.ADD_TASK, 6); // Try max 6 swipes
        clickElement(Locators.ADD_TASK);


        //Adding Task

        logger.info("Adding Task is getting started..");
        enterText(Locators.INPUT_TITLE, "Nikesh Automation First");
        logger.info("Select Priority..");
        clickElement(Locators.ASSIGN_PRIORITY);
        String expectedValue = getText(Locators.OPTION_HEADER);
        Assert.assertEquals(expectedValue, "Select a priority");
        clickElement(Locators.PRIORITY_SELECTION);
        logger.info("Selecting Checklist..");
        clickElement(Locators.SELECT_CHECK_LIST);
        enterText(Locators.ENTER_CHECKLIST, "CheckList Item1");
        clickElement(Locators.CLICK_ADD_CHECKLIST);
        clickElement(Locators.CLICK_OUTSIDE);
        logger.info("Selecting Project..");
        clickElement(Locators.SELECT_PROJECT_CLICK);
        enterText(Locators.SELECT_PROJECT_TEXT, "Nikesh First Project");
        clickElement(Locators.SAVE_PROJECT);

        logger.info("Date Selection.."+inputDate);
        selectDate();
        logger.info("Date Selection is successful.."+inputDate);

        logger.info("Time Selection...");
        clickElement(Locators.CLICK_TIME);
        selectTime();


        clickElement(Locators.SAVE_TASK);
       /* WebDriverWait wait_1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toastElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                Locators.TOAST_BAR_MSG
        ));
        String toastMsg = toastElement.getText();
        logger.info("Toast Message is:"+toastMsg);
        Assert.assertEquals(toastMsg,"Your task was saved.");
*/
        //Verify Task added
        logger.info("Verify Task has been created successfully..");
        wait.until(ExpectedConditions.elementToBeClickable(Locators.HOME_BTN));
        logger.info("On Home Page..");
        clickElement(Locators.HOME_BTN);
        clickElement(Locators.CLICK_TASK);

        //Tasks Deletion
        logger.info("Deletion of Task...");
        clickElement(Locators.CLICK_DELETE);
        clickElement(Locators.DELETE_BTN);
        clickElement(Locators.YES_DELETE_BTN);
        logger.info("Created Task has been successfully deleted..");

    }

}
