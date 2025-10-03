package pageObjects;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class TimesheetPageObject {
    public TimesheetPageObject(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
        @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/tm_add_schedule_img")
        private WebElement AddTimesheet;
        public WebElement AddTimesheet () {
            return AddTimesheet;
        }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/time_sheet_edit_text")
    private WebElement TimesheetName;
    public WebElement TimesheetName () {
        return TimesheetName;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/time_sheet_descripition_edit_text")
    private WebElement Timesheetdescription;
    public WebElement Timesheetdescription () {
        return Timesheetdescription;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/schedule_mode_edit_text")
    private WebElement schedule_mode_edit_text;
    public WebElement schedule_mode_edit_text () {
        return schedule_mode_edit_text;
    }
    @AndroidFindBy(id = "    com.ngteco.ngtecooffice:id/repeat_cycle_edit_text\n")
    private WebElement repeat_cycle_edit_text;
    public WebElement repeat_cycle_edit_text () {
        return repeat_cycle_edit_text;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/auto_check1")
    private WebElement auto_check1;
    public WebElement auto_check1 () {
        return auto_check1;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/auto_check2")
    private WebElement auto_check2;
    public WebElement auto_check2 () {
        return auto_check2;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/error_text_statistic_rule_mode")
    private WebElement error_text_statistic_rule_mode;
    public WebElement error_text_statistic_rule_mode () {
        return error_text_statistic_rule_mode;
    }




    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/auto_check3\n")
    private WebElement auto_check3;
    public WebElement auto_check3 () {
        return auto_check3;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/auto_check4")
    private WebElement auto_check4;
    public WebElement auto_check4 () {
        return auto_check4;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/auto_check5\n")
    private WebElement auto_check5;
    public WebElement auto_check5 () {
        return auto_check5;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/normal_button")
    private WebElement normal_button;
    public WebElement normal_button () {
        return normal_button;
    }
    @AndroidFindBy(id = "    com.ngteco.ngtecooffice:id/flexible_button\n")
    private WebElement flexible_button;
    public WebElement flexible_button () {
        return flexible_button;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/check_in_start_et")
    private WebElement check_in_start_et;
    public WebElement check_in_start_et () {
        return check_in_start_et;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/back_btn")
    private WebElement back_btn;
    public WebElement back_btn () {
        return back_btn;
    }





    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/check_in_et")
    private WebElement check_in_et;
    public WebElement check_in_et () {
        return check_in_et;
    }

    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/check_out_et")
    private WebElement check_out_et;
    public WebElement check_out_et () {
        return check_out_et;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/check_out_end_et")
    private WebElement check_out_end_et;
    public WebElement check_out_end_et () {
        return check_out_end_et;
    }

    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/day_change_time_et")
    private WebElement day_change_time_et;
    public WebElement day_change_time_et () {
        return day_change_time_et;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/punch_interval_edit_text")
    private WebElement punch_interval_edit_text;
    public WebElement punch_interval_edit_text () {
        return punch_interval_edit_text;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/long_work_hours_edit_text\n")
    private WebElement long_work_hours_edit_text;
    public WebElement long_work_hours_edit_text () {
        return long_work_hours_edit_text;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/statistic_rule_mode_edit_text")
    private WebElement statistic_rule_mode_edit_text;
    public WebElement statistic_rule_mode_edit_text () {
        return statistic_rule_mode_edit_text;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/btn_break_time")
    private WebElement btn_break_time;
    public WebElement btn_break_time () {
        return btn_break_time;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/repeat_break_time_edit_text\n")
    private WebElement repeat_break_time_edit_text;
    public WebElement repeat_break_time_edit_text () {
        return repeat_break_time_edit_text;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/from_edittext")
    private WebElement from_edittext;
    public WebElement from_edittext () {
        return from_edittext;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/to_edit_text")
    private WebElement to_edit_text;
    public WebElement to_edit_text () {
        return to_edit_text;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/auto_deducted_edit_text\n")
    private WebElement auto_deducted_edit_text;
    public WebElement auto_deducted_edit_text () {
        return auto_deducted_edit_text;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/bt_save_user\n")
    private WebElement bt_save_user;
    public WebElement bt_save_user () {
        return bt_save_user;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/bt_cancel_user")
    private WebElement bt_cancel_user;
    public WebElement bt_cancel_user () {
        return bt_cancel_user;
    }






    @AndroidFindBy(id = "(//android.widget.ImageView[@content-desc=\"More Content\"])[1]\n")
    private WebElement More_Content;
    public WebElement More_Content () {
        return More_Content;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/tv_view_record")
    private WebElement tv_view_record;
    public WebElement tv_view_record () {
        return tv_view_record;
    }
    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/delete_record")
    private WebElement delete_record;
    public WebElement delete_record () {
        return delete_record;
    }

    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/break_time_cl")
    private WebElement optionStaticRuleMode;
    public WebElement optionStaticRuleMode () {
        return optionStaticRuleMode;
    }

    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/btn_break_time")
    private WebElement breakTimeToggle;
    public WebElement breakTimeToggle () {
        return breakTimeToggle;
    }







}
