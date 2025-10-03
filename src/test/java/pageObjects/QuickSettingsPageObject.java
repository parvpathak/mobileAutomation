package pageObjects;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QuickSettingsPageObject {

    public WebDriverWait wait;

    public QuickSettingsPageObject(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/bt_cancel_user")
    private WebElement skipStepBtn;
    public WebElement skipStepBtn() {
        return skipStepBtn;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/bt_save")
    private WebElement nextStepBtn;
    public WebElement nextStepBtn() {
        return nextStepBtn;
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/close")
    private WebElement closeBtn;
    public WebElement closeBtn() {
        return closeBtn;
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/search_bar")
    private WebElement personInputSearchField;
    public WebElement personInputSearchField() {
        return personInputSearchField;
    }

    //fields for add employee

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/add_employee")
    private WebElement addEmployeeBtn;
    public WebElement addEmployeeBtn() {
        return addEmployeeBtn;
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/person_id_edittext")
    private WebElement personId;
    public WebElement personId() {
        return personId;
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/department_edittext")
    private WebElement personDepartmentDropdown;
    public WebElement personDepartmentDropdown() {
        return personDepartmentDropdown;
    }

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@content-desc='Radio Button'])[2]")
    private WebElement defaultDeptRadioButton;
    public WebElement defaultDeptRadioButton() {
        return defaultDeptRadioButton;
    }

    @AndroidFindBy(id = "com.ngteco.ngtecooffice:id/bt_save_user")
    private WebElement deptConfirmBtn;
    public WebElement deptConfirmBtn() {
        return deptConfirmBtn;
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/first_name_edittext")
    private WebElement personFirstName;
    public WebElement personFirstName() {
        return personFirstName;
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/last_name_edittext")
    private WebElement personLastName;
    public WebElement personLastName() {
        return personLastName;
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/bt_save_user")
    private WebElement personSaveBtn;
    public WebElement personSaveBtn() {
        return personSaveBtn;
    }


    @AndroidFindBy(xpath="(//android.widget.CheckBox[@resource-id='com.ngteco.ngtecooffice:id/select_all_checkbox'])[1]")
    private WebElement empCheckBox;
    public WebElement empCheckBox() {
        return empCheckBox;
    }

    //for add timesheet
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/add_timesheet")
    private WebElement addTimesheetBtn;
    public WebElement addTimesheetBtn() {
        return addTimesheetBtn;
    }

}