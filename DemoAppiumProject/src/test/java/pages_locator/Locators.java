package pages_locator;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class Locators {
    public static final By  GET_STARTED = By.id("com.fenchtose.reflog:id/cta_next");
    public static final By SKIP_ELEMENT = By.id("com.fenchtose.reflog:id/cta_skip");
    public static final By CONTINUE_BTN = By.id("com.fenchtose.reflog:id/cta_continue");
    public static final By TASK_INPUT = By.id("com.fenchtose.reflog:id/fab");
    public static final By TASK_TODAY = By.xpath("//android.widget.TextView[@resource-id='com.fenchtose.reflog:id/title' and @text='Add task for today']");
    public static final By INPUT_TITLE = By.id("com.fenchtose.reflog:id/title");
    public static final By ASSIGN_PRIORITY = By.id("com.fenchtose.reflog:id/option_assign_priority");
    public static final By OPTION_HEADER = By.id("com.fenchtose.reflog:id/options_header");
    public static final By PRIORITY_SELECTION = By.xpath("//android.widget.TextView[@text='Urgent']");
    public static final By SELECT_CHECK_LIST = By.id("com.fenchtose.reflog:id/header");
    public static final By ENTER_CHECKLIST = By.id("com.fenchtose.reflog:id/title");
    public static final By CLICK_ADD_CHECKLIST = By.id("com.fenchtose.reflog:id/save_cta");
    public static final By CLICK_OUTSIDE = By.id("com.fenchtose.reflog:id/touch_outside");
    public static final By SELECT_PROJECT_CLICK = By.id("com.fenchtose.reflog:id/option_board_list");
    public static final By SELECT_PROJECT_TEXT = By.id("com.fenchtose.reflog:id/title");
    public static final By SAVE_PROJECT = By.id("com.fenchtose.reflog:id/save_cta");
    public static final By SAVE_TASK = By.id("com.fenchtose.reflog:id/plus_cta");
    public static final By HOME_BTN = By.id("com.fenchtose.reflog:id/bar_navigation_option");
    public static final AppiumBy NUM_OF_TASKS = (AppiumBy) AppiumBy.androidUIAutomator("new UiSelector().text(\"1\")");
    public static final By CLICK_TASK = By.xpath("//android.widget.LinearLayout/android.widget.TextView[@resource-id='com.fenchtose.reflog:id/title']");
    public static final By CLICK_DELETE = By.id("com.fenchtose.reflog:id/bar_option_1");
    public static final By DELETE_BTN = By.id("com.fenchtose.reflog:id/option_delete_log");
    public static final By YES_DELETE_BTN = By.id("android:id/button2");
    public static final AppiumBy ADD_TASK = (AppiumBy) AppiumBy.androidUIAutomator("new UiSelector().text(\"Add task\").instance(0)");
    public  static final By TITLE_BAR = By.id("com.fenchtose.reflog:id/bar_title");
    public  static  final By SELECT_DATE = By.id("com.fenchtose.reflog:id/date");
    public  static  final By DATE_TITLE = By.id("com.fenchtose.reflog:id/date_title");
    public  static  final  By DATE_NEXT = By.id("com.fenchtose.reflog:id/date_next");
    public  static  final  By DATE_PREV = By.id("com.fenchtose.reflog:id/date_prev");
    public  static  final  By CLICK_SELECT_DATE = By.id("com.fenchtose.reflog:id/select_cta");
    public static final By CLICK_TIME = By.id("com.fenchtose.reflog:id/time");
    public  static  final  By CLICK_OK_BTN = By.id("com.fenchtose.reflog:id/material_timepicker_ok_button");
    public static  final  By PM_BTN = By.id("com.fenchtose.reflog:id/material_clock_period_pm_button");
    public  static  final  By OK_TIME_BTN = By.id("com.fenchtose.reflog:id/material_timepicker_ok_button");
    public  static final  By TOAST_BAR_MSG = By.xpath("(//android.widget.Toast)[1]");


}
