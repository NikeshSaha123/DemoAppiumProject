package nikesh_automation_mobile;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages_locator.Locators;


public class BaseTest {
    public AndroidDriver driver;
    public AppiumDriverLocalService service;
    private static final Logger logger = LogManager.getLogger(BaseTest.class);
    String inputDate="16 January 2025";
    String targetMonthYear="January 2025";
    String targetDay="16";
    String hours= "10";
    String minutes= "55";
    String am_pm= "pm";



    public void enterText(By locator, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }

    public void clickElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.click();
    }

    public static AppiumBy getDaySelector(String day) {
        return (AppiumBy) AppiumBy.androidUIAutomator("new UiSelector().text(\"" + day + "\")");
    }

    public static AppiumBy getTimeSelector(String time) {
        return (AppiumBy) AppiumBy.androidUIAutomator("new UiSelector().text(\"" + time + "\")");
    }

    public  static By am_pm_Selection(String am_pm)
    {
        return  By.id("com.fenchtose.reflog:id/material_clock_period_"+am_pm+"_button");
    }

    public void selectTime()
    {
        clickElement(getTimeSelector(hours));
        clickElement(getTimeSelector(minutes));
        clickElement(am_pm_Selection(am_pm));
        clickElement(Locators.CLICK_OK_BTN);
    }

    public void selectDate()
    {
        clickElement(Locators.SELECT_DATE);
        DateTimeFormatter formatter= DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
        int maxRetries = 12;
        int retries = 0;

        String currentDateText=getText(Locators.DATE_TITLE).trim();
        YearMonth current=YearMonth.parse(currentDateText,formatter);
        YearMonth target=YearMonth.parse(targetMonthYear,formatter);


        while (!current.equals(target) && retries < maxRetries) {
            if(current.isBefore(target))
                clickElement(Locators.DATE_NEXT);
            else
                clickElement(Locators.DATE_PREV);
            currentDateText=getText(Locators.DATE_TITLE).trim();
            current=YearMonth.parse(currentDateText,formatter);
            retries++;
        }

        if (!current.equals(target)) {
            logger.error("Desired date '" + target + "' not found in calendar.");
            throw new RuntimeException("Failed to select desired date: " + targetMonthYear);
        } else {
            logger.info("Selecting Day:"+targetDay);
            clickElement(getDaySelector(targetDay));
            logger.info("Date selected: " + target);
            clickElement(Locators.CLICK_SELECT_DATE);
        }

    }


    public void scrollUntilVisible(AndroidDriver driver, AppiumBy locator, int maxSwipes) {
        int swipeCount = 0;

        while (swipeCount < maxSwipes) {
            List<WebElement> elements = driver.findElements(locator);

            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                logger.info("Element found after " + swipeCount + " swipes");
                return;
            }

            swipeUp(driver);
            swipeCount++;
        }

    }

    public void swipeUp(AndroidDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }




    @BeforeClass
    public void configureAppium() throws MalformedURLException, URISyntaxException {

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setPlatformVersion("16.0")
                .setDeviceName("NikeshEmulator")
                .setAutomationName("UiAutomator2")
                .setFullReset(false)
                .setNoReset(false)
                .setNewCommandTimeout(Duration.ofSeconds(300))
                //setApp("C://Users//nikesh.kumar//DemoAppiumProject//DemoAppiumProject//src//test//java//resources//cm-aptoide-pt-12058-70501565-8e2b75f538c5f4d73a7bd621a3e9ad71.apk");
                .setAppPackage("com.fenchtose.reflog")
                .setAppActivity("com.fenchtose.reflog.MainActivity");

        options.setCapability("ignoreHiddenApiPolicyError", true);
        options.setCapability("forceAppLaunch", true);
        driver = new AndroidDriver(new URI("http://172.31.113.150:4723/").toURL(), options);
    }


    @AfterClass
    public void tearDown() {
        if (driver != null)
            driver.quit();
            logger.info("Session has been Closed....");
    }


}
