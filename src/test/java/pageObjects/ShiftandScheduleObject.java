package pageObjects;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ShiftandScheduleObject {
    public ShiftandScheduleObject(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/tm_add_schedule_img\n")
    private WebElement tm_add_schedule_img;

    public WebElement tm_add_schedule_img() {
        return tm_add_schedule_img;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/schedule_mode_edit_text")
    private WebElement SelectPerson;

    public WebElement SelectPerson() {
        return SelectPerson;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/select_time_sheet_edit_text\n")
    private WebElement select_time_sheet_edit_text;

    public WebElement select_time_sheet_edit_text() {
        return select_time_sheet_edit_text;
    }
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup")
    private WebElement getTimesheet;

    public WebElement getTimesheet() {
        return getTimesheet;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/btn_confirm\n")
    private WebElement btn_confirm;

    public WebElement btn_confirm() {
        return btn_confirm;
    }

    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/start_date_edit_text\n")
    private WebElement start_date_edit_text;

    public WebElement start_date_edit_text() {
        return start_date_edit_text;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/end_date_edit_text")
    private WebElement end_date_edit_text;

    public WebElement end_date_edit_text() {
        return end_date_edit_text;
    }
    @AndroidFindBy(id = " com.ngteco.ngtecooffice:id/bt_save\n")
    private WebElement bt_save;

    public WebElement bt_save() {
        return bt_save;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/bt_cancel")
    private WebElement bt_cancel;

    public WebElement bt_cancel() {
        return bt_cancel;
    }


}