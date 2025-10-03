package pageObjects;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class MendAttendancePunchPageObject {
    public MendAttendancePunchPageObject(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/add_img")
    private WebElement AddMendAttendance;
    public WebElement AddMendAttendance() {
        return AddMendAttendance;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/select_user_et")
    private WebElement Selectperson;
    public WebElement Selectperson() {
        return Selectperson;
    }
    @AndroidFindBy(xpath="/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.TextView[1]")
    private WebElement getSelectperson;
    public WebElement getSelectperson() {
        return getSelectperson;
}

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/btn_confirm")
    private WebElement btn_confirm;
    public WebElement btn_confirm() {
        return btn_confirm;
    }

    @AndroidFindBy(xpath="/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup\n")
    private WebElement personclick;
    public WebElement personclick() {
        return personclick;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/att_punch_date_et")
    private WebElement att_punch_date_et;
    public WebElement att_punch_date_et() {
        return att_punch_date_et;
    }
    @AndroidFindBy(id="android:id/button1")
    private WebElement buttonok;
    public WebElement buttonok() {
        return buttonok;
    }
    @AndroidFindBy(id=" android:id/button2")
    private WebElement buttoncancel;
    public WebElement buttoncancel() {
        return buttoncancel;
    }
    @AndroidFindBy(id="acom.ngteco.ngtecooffice:id/title1")
    private WebElement MendAttendancepage;
    public WebElement MendAttendancepage() {
        return MendAttendancepage;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/filter\n")
    private WebElement Filterlist;
    public WebElement Filterlist() {
        return Filterlist;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/bt_clear\n")
    private WebElement FilterClear;
    public WebElement FilterClear() {
        return FilterClear;
    }
    @AndroidFindBy(id=" com.ngteco.ngtecooffice:id/bt_apply")
    private WebElement FilterApply;
    public WebElement FilterApply() {
        return FilterApply;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/empty_data")
    private WebElement EmptyDate;
    public WebElement EmptyDate() {
        return EmptyDate;
    }





    @AndroidFindBy(id=" com.ngteco.ngtecooffice:id/cl_btn_cancel_save")
    private WebElement Selectbothdateserror;
    public WebElement Selectbothdateserror() {
        return Selectbothdateserror;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/schedule_1")
    private WebElement SelectStartDate;
    public WebElement SelectStartDate() {
        return SelectStartDate;
    }
    @AndroidFindBy(id=" com.ngteco.ngtecooffice:id/schedule_2")
    private WebElement SelectEndDate;
    public WebElement SelectEndDate() {
        return SelectEndDate;
    }






    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/back_btn")
    private WebElement BackArrow;
    public WebElement BackArrow() {
        return BackArrow;
    }
    @AndroidFindBy(id=" com.ngteco.ngtecooffice:id/attendence_title")
    private WebElement attendencePage;
    public WebElement attendencePage() {
        return attendencePage;
    }
    @AndroidFindBy(xpath="(//android.widget.ImageView[@content-desc=\"More Content\"])[1]\n")
    private WebElement MoreContent;
    public WebElement MoreContent() {
        return MoreContent;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/tv_edit_record\n")
    private WebElement EditRecord;
    public WebElement EditRecord() {
        return EditRecord;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/time")
    private WebElement UpdateTime;
    public WebElement UpdateTime() {
        return UpdateTime;
    }


    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/att_punch_time_et")
    private WebElement att_punch_time_et;
    public WebElement att_punch_time_et() {
        return att_punch_time_et;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/bt_save_user")
    private WebElement bt_save_user;
    public WebElement bt_save_user() {
        return bt_save_user;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/bt_cancel_user")
    private WebElement bt_cancel_user;
    public WebElement bt_cancel_user() {
        return bt_cancel_user;
    }
    @AndroidFindBy(id="  com.ngteco.ngtecooffice:id/delete_record")
    private WebElement delete_record;
    public WebElement delete_record() {
        return delete_record;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/delete")
    private WebElement ConfirmDelete;
    public WebElement ConfirmDelete() {
        return ConfirmDelete;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/cancel")
    private WebElement CancelDelete;
    public WebElement CancelDelete() {
        return CancelDelete;
    }




    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/error_text_select_user")
    private WebElement error_text_select_user;
    public WebElement error_text_select_user() {
        return error_text_select_user;
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/error_text_punch_date")
    private WebElement error_text_punch_date;
    public WebElement error_text_punch_date() {
        return error_text_punch_date;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/error_text_punch_time")
    private WebElement error_text_punch_time;
    public WebElement error_text_punch_time() {
        return error_text_punch_time;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/search_bar")
    private WebElement search_bar;
    public WebElement search_bar() {
        return search_bar;
    }
    @AndroidFindBy(xpath="/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.TextView[1]\n")
    private WebElement Selectelement;
    public WebElement Selectelement() {
        return Selectelement;
    }


    @AndroidFindBy(xpath="   android:id/toggle_mode")
    private WebElement Keyboard;
    public WebElement Keyboard() {
        return Keyboard;
    }


    @AndroidFindBy(xpath="android:id/input_hour")
    private WebElement inputhour;
    public WebElement inputhour() {
        return inputhour;
    }
    @AndroidFindBy(xpath="android:id/hour_label_holder")
    private WebElement validtimeerror;
    public WebElement validtimeerror() {
        return validtimeerror;
    }













}
