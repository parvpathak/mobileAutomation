package pageObjects;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AttendancePageObject {
    public AttendancePageObject(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/tv_p_view_b")
    private WebElement MendAttendance;
    public WebElement MendAttendance() {
        return MendAttendance;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/bt_clear")
    private WebElement ClearFilter;
    public WebElement ClearFilter() {
        return ClearFilter;
    }




    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/tv_view_c")
    private WebElement Timesheet;
    public WebElement Timesheet() {
        return Timesheet;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/cv_shift_schedule")
    private WebElement cv_shift_schedule;
    public WebElement cv_shift_schedule() {
        return cv_shift_schedule;
    }




}
