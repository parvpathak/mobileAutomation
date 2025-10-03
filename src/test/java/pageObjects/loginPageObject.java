package pageObjects;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;


public class loginPageObject {
	private AndroidDriver driver;
	private WebDriverWait wait;

	public loginPageObject(AppiumDriver driver) {
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}


	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/email_edit_text")
	private WebElement email;
	public WebElement getemailid() {
		return email;
	}

	@AndroidFindBy(id="com.ngteco.ngtecooffice:id/auto_check")
	private WebElement autologincheckbox;
	public WebElement autoLoginCheckBox() {
		return autologincheckbox;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/password_edit_text")
	private WebElement password;
	public WebElement getPasswordField() {
		return password;
	}

	@AndroidFindBy(id="com.ngteco.ngtecooffice:id/signin_button")
	private WebElement signupbutton;
	public WebElement getsignupbutton() {
		return signupbutton;
	}

	private By serverUpdateToast = By.xpath("//android.widget.Toast[@text='Updated the Server Successfully']");
	public By getServerUpdateMessage() {
		return serverUpdateToast;
	}

	private By inCorrectAuthToast = By.xpath("//android.widget.Toast[@text='Incorrect authentication credentials.']");
	public By getIncorrectAuthToastMessage() {
		return inCorrectAuthToast;
	}

	private By Toast = By.xpath("//android.widget.Toast[@text='Success']");
	public By getSuccessToastMessage() {
		return Toast;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/nextButton")
	private WebElement newFeatureToast;
	public WebElement newFeatureToast() {
		return newFeatureToast;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/nextButton")
	private List<WebElement> newFeatureToastList;
	public boolean isNewFeatureToastDisplayed() {
		return !newFeatureToastList.isEmpty();
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/navigation_settings")
	private WebElement setupButton;
	public WebElement getSetupButton() {
		return setupButton;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/settings_title")
	private WebElement setupPageTittle;
	public WebElement getSetupPageTittle() {
		return setupPageTittle;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/tv_sub_duration")
	private WebElement subscriptionStatus;
	public WebElement getSubscriptionStatus() {
		return subscriptionStatus;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/logout")
	private WebElement logoutButton;
	public WebElement getLogoutButton() {
		return logoutButton;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/btn_logout")
	private WebElement logoutConfirmationToast;
	public WebElement getLogoutConfirmationToast() {
		return logoutConfirmationToast;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/btn_logout")
	private WebElement logoutConfirmButton;
	public WebElement LogoutConfirmButton() {
		return logoutConfirmButton;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/signIn_tv")
	private WebElement signInPageConfirmationText;
	public WebElement signInPageConfirmationText() {
		return signInPageConfirmationText;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/tvSelectOrg")
	private WebElement organizationPageHeader;
	public WebElement getOrganizationPageHeader() {
		return organizationPageHeader;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/btnCreateOrg")
	private WebElement organizationEnterBtn;
	public WebElement organizationEnterBtn() {
		return organizationEnterBtn;
	}

	private By organizationSelectionError = By.id("com.ngteco.ngtecooffice:id/error_text_org_name");
	public By organizationSelectionError() {
		return organizationSelectionError;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/back_t_signin")
	private WebElement btnBackToSignIn;
	public WebElement getBackToSignInButton() {
		return btnBackToSignIn;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/organization_name_text")
	private WebElement organizationDropdownElement;
	public WebElement OrganizationDropdown() {
		return organizationDropdownElement;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/delete_button")
	private WebElement deleteAccountBtn;
	public WebElement deleteAccountBtn() {
		return deleteAccountBtn;
	};

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/delete_account")
	private WebElement deleteAccountConfirmationToast;
	public WebElement deleteAccountConfirmationToast() {
		return deleteAccountConfirmationToast;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/delete")
	private WebElement deleteAccountConfirmBtn;
	public WebElement deleteAccountConfirmBtn() {
		return deleteAccountConfirmBtn;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/delete_acc_desc")
	private WebElement deleteErrorMessage;
	public WebElement deleteErrorMessage() {
		return deleteErrorMessage;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/okay")
	private WebElement deleteErrorOkButton;
	public WebElement deleteErrorOkButton() {
		return deleteErrorOkButton;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/cancel")
	private WebElement deleteAccountCancelBtn;
	public WebElement deleteAccountCancelBtn() {
		return deleteAccountCancelBtn;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/btnCreateOrg")
	private WebElement enterBtn;
	public WebElement enterBtn() {
		return enterBtn;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/orgtxt")
	private WebElement dashboardHeader;
	public WebElement dashboardHeader() {
		return dashboardHeader;
	}

	////forgot Password:
	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/forget_pass_txt")
	private WebElement forgotPasswordBtn;
	public WebElement forgotPasswordBtn() {
		return forgotPasswordBtn;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/forgotpass_tv")
	private WebElement forgotPasswordHeader;
	public WebElement forgotPasswordHeader() {
		return forgotPasswordHeader;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/emailEditText")
	private WebElement emailField;
	public WebElement emailField() {
		return emailField;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/error_text_email")
	private WebElement fetchEmailTextError;
	public WebElement fetchEmailTextError() {
		return fetchEmailTextError;
	}

	private By fetchUserNotExistToast = By.xpath("//android.widget.Toast[@text='User does not exist.']");
	public By fetchUserNotExistToast() {
		return fetchUserNotExistToast;
	}

	private By fetchPasswordRestToast = By.xpath("//android.widget.Toast[@text='Reset password link sent to registered email successfully.']");
	public By fetchPasswordRestToast() {
		return fetchPasswordRestToast;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/sendlink_button")
	private WebElement sendLinkBtn;
	public WebElement sendLinkBtn() {
		return sendLinkBtn;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/back_t_signin")
	private WebElement backToSignInBtn;
	public WebElement backToSignInBtn() {
		return backToSignInBtn;
	}

	////Sign Up:
	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/tv_signUp")
	private WebElement signUpLinkText;
	public WebElement signUpLinkText() {
		return signUpLinkText;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/signup_tv")
	private WebElement fetchSignUpHeader;
	public WebElement fetchSignUpHeader() {
		return fetchSignUpHeader;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/first_name_edit_text")
	private WebElement signUpFirstName;
	public WebElement signUpFirstName() {
		return signUpFirstName;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/error_text_first")
	private WebElement signUpFirstNameErrorText;
	public WebElement signUpFirstNameErrorText() {
		return signUpFirstNameErrorText;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/last_name_edit_text")
	private WebElement signUpLastName;
	public WebElement signUpLastName() {
		return signUpLastName;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/error_text_last")
	private WebElement signUpLastNameErrorText;
	public WebElement signUpLastNameErrorText() {
		return signUpLastNameErrorText;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/email_edit_text")
	private WebElement signUpEmail;
	public WebElement signUpEmail() {
		return signUpEmail;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/error_text_email")
	private WebElement signUpEmailErrorText;
	public WebElement signUpEmailErrorText() {
		return signUpEmailErrorText;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/password_edit_text")
	private WebElement signUpPassword;
	public WebElement signUpPassword() {
		return signUpPassword;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/password_toggle")
	private WebElement signUpPasswordEyeToggle;
	public WebElement signUpPasswordEyeToggle() {
		return signUpPasswordEyeToggle;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/error_text_password")
	private WebElement signUpPasswordErrorText;
	public WebElement signUpPasswordErrorText() {
		return signUpPasswordErrorText;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/confirm_password_edit_text")
	private WebElement signUpConfirmPassword;
	public WebElement signUpConfirmPassword() {
		return signUpConfirmPassword;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/confirm_password_toggle")
	private WebElement signUpConfirmPasswordEyeToggle;
	public WebElement signUpConfirmPasswordEyeToggle() {
		return signUpConfirmPasswordEyeToggle;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/error_text_confirm_password")
	private WebElement signUpConfirmPasswordErrorText;
	public WebElement signUpConfirmPasswordErrorText() {
		return signUpConfirmPasswordErrorText;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/auto_check1")
	private WebElement userAgreementCheckBox;
	public WebElement userAgreementCheckBox() {
		return userAgreementCheckBox;
	}

	private final By fetchUserAgreementToast = By.xpath("//android.widget.Toast[@text='Please agree to the user agreement']");
	public By fetchUserAgreementToast() {
		return fetchUserAgreementToast;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/auto_check2")
	private WebElement privacyPolicyCheckBox;
	public WebElement privacyPolicyCheckBox() {
		return privacyPolicyCheckBox;
	}

	private final By fetchPrivacyPolicyToast = By.xpath("//android.widget.Toast[@text='Please agree to the privacy policy']");
	public By fetchPrivacyPolicyToast() {
		return fetchPrivacyPolicyToast;
	}

	private final By userAlreadyExistToast = By.xpath("//android.widget.Toast[@text='User already exist.']");
	public By fetchUserAlreadyExistToast() {
		return userAlreadyExistToast;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/signup_button")
	private WebElement signUpBtn;
	public WebElement signUpBtn() {
		return signUpBtn;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/tv_signIn")
	private WebElement signInLinkText;
	public WebElement signInLinkText() {
		return signInLinkText;
	}
	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/down_arrow_img1")
	private WebElement switchLanguageDropDown;
	public WebElement switchLanguageDropDown() {
		return switchLanguageDropDown;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/language_text")
	private WebElement selectLanguage;
	public WebElement selectLanguage(){
		return selectLanguage;
	}
	@AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"com.ngteco.ngtecooffice:id/language_text\" and @text=\"中文简体\"]")
	private WebElement chineseLanguage;
	public WebElement chineseLanguage() {
		return chineseLanguage;
	}

	////Employee Login:

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/employeeButton")
	private WebElement employeeRole;
	public WebElement employeeRole() {
		return employeeRole;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/adminButton")
	private WebElement adminRole;
	public WebElement adminRole() {
		return adminRole;
	}

	@AndroidFindBy(id = "com.ngteco.ngtecooffice:id/calenderTitle")
	private WebElement calenderTittle;
	public WebElement calenderTittle(){
		return calenderTittle;
	}

	private WebElement calenderTittleLocator;
	public By calenderTittleLocator() {
		return By.id("com.ngteco.ngtecooffice:id/calenderTitle");
	}

	private final By invalidRoleToast = By.xpath("//android.widget.Toast[@text=\"Selected Role is not linked to your account. Please choose a valid Role.\"]");
	public By invalidRoleToast() {
		return invalidRoleToast;
	}

	public By organizationLocator() {
		return By.id("com.ngteco.ngtecooffice:id/tvSelectOrg");
	}


}
































