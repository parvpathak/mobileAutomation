package pageObjects;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashBoardPageObject {

    private WebDriverWait wait;

    public DashBoardPageObject(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/quick_start")
    private WebElement QuickSettingButton;
    public WebElement QuickSettingButton() {
        return QuickSettingButton;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/today_txt")
    private WebElement today_txt;
    public WebElement today_txt() {
        return today_txt;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/week_txt")
    private WebElement week_txt;
    public WebElement week_txt() {
        return week_txt;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/month_txt")
    private WebElement month_txt;
    public WebElement month_txt() {
        return month_txt;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/device_see_all")
    private WebElement device_see_all;
    public WebElement device_see_all() {
        return device_see_all;
    }
    @AndroidFindBy(xpath="/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup/android.view.ViewGroup/android.widget.LinearLayout[2]/android.widget.LinearLayout[1]/android.widget.TextView[2]\n")
    private WebElement device_list;
    public WebElement device_list() {
        return device_list;
    }
  @AndroidFindBy(id="com.ngteco.ngtecooffice:id/empty_data")
    private WebElement empty_data;
    public WebElement empty_data() {
        return empty_data;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/deviceImage")
    private WebElement deviceImage;
    public WebElement deviceImage() {
        return deviceImage;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/txt_device_name\n")
    private WebElement txt_device_name;
    public WebElement txt_device_name() {
        return txt_device_name;
    }
    @AndroidFindBy(id="com.ngteco.ngtecooffice:id/txt_site")
    private WebElement txt_site;
    public WebElement txt_site() {
        return txt_site;
    }
    @AndroidFindBy(xpath="//android.widget.FrameLayout[@content-desc=\"Attendance\"]/android.widget.FrameLayout/android.widget.ImageView\n")
    private WebElement Attendance;
    public WebElement Attendance() {
        return Attendance;
    }























}
