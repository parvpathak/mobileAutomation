package StepDefinitions;

import java.util.List;
import java.util.Properties;

import io.appium.java_client.MobileBy;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;

import Utilities.ReusableMethods;
import Utilities.baseClass;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class stepDefinition extends baseClass {
	public AndroidDriver driver;
	private Scenario scenario;
	private static final Logger skippedLogger = Logger.getLogger("skippedScenarios");
	private static final Logger failedLogger = Logger.getLogger("failedScenarios");
	private StringBuilder stepsText = new StringBuilder();
	private ReusableMethods reuse;
	private WebDriverWait wait;
	private pageObjects.loginPageObject login;
	private Properties props;
	private DashBoardPageObject dashboard;
	private QuickSettingsPageObject quicksetting;
	private AttendancePageObject attendance;
	private TimesheetPageObject timesheet;
private ShiftandScheduleObject shiftandSchedule;
	private MendAttendancePunchPageObject mendAttendance;

	@Before("@NGTeco")
	public void setup(Scenario scenario) throws IOException, InterruptedException {
		this.scenario = scenario;

		// Stop any old service
		stopService();

		// Start Appium service
		startService();

		// Load properties
		props = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/data.properties");
		props.load(fis);

		// Initialize driver
		String appPath = System.getProperty("user.dir") + "/src/test/resources/ApkFolder/NGTeco.apk";
		driver = initializeDrivers(
				props.getProperty("platform"),
				props.getProperty("platformVersion"),
				props.getProperty("deviceName"),
				appPath
		);

		ExtentCucumberAdapter.addTestStepLog("Driver Initialized");

		// Initialize page objects
		login = new loginPageObject(driver);
		dashboard = new DashBoardPageObject(driver);
		quicksetting = new QuickSettingsPageObject(driver);
		attendance = new AttendancePageObject(driver);
		mendAttendance = new MendAttendancePunchPageObject(driver);
		timesheet = new TimesheetPageObject(driver);
		shiftandSchedule = new ShiftandScheduleObject(driver);

		// Utilities
		reuse = new ReusableMethods(driver);
		reuse.screenRecordstartwithOptions();

		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	@After("@NGTeco")
	public void teardown() {
		try {
			String timestamp = ReusableMethods.getTimeStamp();
			if (scenario.isFailed()) {
				failedLogger.error("Scenario Failed: " + scenario.getName());
				if (reuse != null) {
					reuse.takeScreenshots(scenario.getName() + "_" + timestamp);
					reuse.screenRecordstop("FailedTestCase_" + timestamp);
				}
			} else {
				if (reuse != null) {
					reuse.screenRecordstop("PassedTestCase_" + timestamp);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (driver != null) {
				driver.quit();
				driver = null;
			}
			stopService();
		}
	}

	////Environment  Server Setup:
	@Given("User enters staging username NGTecoOffice")
	public void userEntersStagingUsernameNGTecoOffice() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("stagingServerName"));
	}

	@When("User enters staging URL as password to switch server")
	public void userEntersStagingURLAsPasswordToSwitchServer() {
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("NGTecoURL"));
		reuse.performClickAction(login.getsignupbutton());
	}

	@Then("Validate server update toast message")
	public void validateServerUpdateToastMessage() {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
//		WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(
//				login.getServerUpdateMessage()));
//		String actualToast = toast.getAttribute("text");
//		String expectedToast = "Updated the Server Successfully";
//		Assert.assertEquals(actualToast, expectedToast, "Toast message mismatch!");
	}

	/// /TestCases:
	@Given("Enters Valid Email & Password")
	public void entersValidEmailPassword() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("TC01Email"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("TC01Password"));
	}

	@And("select Auto Login checkbox")
	public void selectAutoLoginCheckbox() {
		reuse.selectCheckbox(login.autoLoginCheckBox());
	}

	@When("Click on SignIn Button")
	public void clickOnSignInButton() {
		reuse.performClickAction(login.getsignupbutton());
	}

	@Then("Validate if Login is Successful")
	public void validateIfLoginIsSuccessful() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));

		try {
			WebElement newFeatureToast = wait.until(
					ExpectedConditions.visibilityOf(login.newFeatureToast())
			);

			if (newFeatureToast.isDisplayed()) {
				System.out.println("New Feature toast displayed, navigating back...");
				driver.navigate().back();
				System.err.println("User has logged in Successfully");
			}

		} catch (TimeoutException e) {
			System.err.println("New Feature toast not displayed...");

			WebElement dashboardPage = wait.until(
					ExpectedConditions.visibilityOf(login.dashboardHeader())
			);

			assertTrue(dashboardPage.isDisplayed(),
					"Expected: User should be navigated to the Dashboard." +
							" Actual: Dashboard is not displayed.");
			System.err.println("User has logged in Successfully");
		}
	}

	@And("Logout from application")
	public void logoutFromApplication() {
		System.err.println("Debugging.....");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			WebElement newFeatureToast = wait.until(
					ExpectedConditions.visibilityOf(login.newFeatureToast())
			);

			if (newFeatureToast.isDisplayed()) {
				System.out.println("New Feature toast displayed, navigating back...");
				driver.navigate().back();
			}
		} catch (TimeoutException e) {
			System.out.println("New Feature toast not displayed, proceeding with normal logout...");
		}

		reuse.performClickAction(login.getSetupButton());

		WebElement setupPageTitle = wait.until(
				ExpectedConditions.visibilityOf(login.getSetupPageTittle())
		);
		assertTrue(setupPageTitle.isDisplayed(),
				"Setup page title is not displayed");

		reuse.performClickAction(login.getLogoutButton());

		WebElement logoutConfirmationToast = wait.until(
				ExpectedConditions.visibilityOf(login.getLogoutConfirmationToast())
		);
		assertTrue(logoutConfirmationToast.isDisplayed(),
				"Logout confirmation toast is not displayed");

		reuse.performClickAction(login.LogoutConfirmButton());

		WebElement signInPageConfirmationText = wait.until(
				ExpectedConditions.visibilityOf(login.signInPageConfirmationText())
		);
		assertTrue(signInPageConfirmationText.isDisplayed(),
				"Sign-in page confirmation is not displayed");

		System.out.println("User logged out from the application successfully");
	}

	@Given("Enter login credentials of an old user linked with multiple orgs")
	public void enterLoginCredentialsOfAnOldUserLinkedWithMultipleOrgs() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("multiOrgUserEmail"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("multiOrgUserPassword"));
	}

	@Then("Validate navigation to organization selection page")
	public void validateNavigationToOrganizationSelectionPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement organizationPageHeader = wait.until(ExpectedConditions.visibilityOf(login.getOrganizationPageHeader()));
		assertTrue(organizationPageHeader.isDisplayed(), "Select Organization Page is not navigated");
	}

	@And("Click Enter on organization selection page")
	public void clickEnterOnOrganizationSelectionPage() {
		reuse.performClickAction(login.organizationEnterBtn());
	}

	@Then("Then Verify successful login and redirection to Dashboard")
	public void thenVerifySuccessfulLoginAndRedirectionToDashboard() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement dashboardPage = wait.until(ExpectedConditions
				.visibilityOf(login.dashboardHeader()));

		assertTrue(dashboardPage.isDisplayed(),
				"Expected: User should be navigated to the Dashboard." +
						" Actual: Dashboard is not displayed.");

		System.err.println("User has logged in Successfully");
	}

	@And("Validate error message for organization selection")
	public void validateErrorMessageForOrganizationSelection() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(
				login.organizationSelectionError()));
		String actualToast = toast.getAttribute("text");
		String expectedToast = "Please select organization";
		assertEquals(expectedToast, actualToast, "Toast message mismatch!");
		System.err.println("Cannot login without selecting an organization");
	}

	@And("Click the Back to SignIn button")
	public void clickTheBackToSignInButton() {
		reuse.performClickAction(login.getBackToSignInButton());
	}

	@And("verify redirection to the SignIn page")
	public void verifyRedirectionToTheSignInPage() {
		WebElement signInPageConfirmationText = wait.until(ExpectedConditions.visibilityOf(login.signInPageConfirmationText()));
		assertTrue(signInPageConfirmationText.isDisplayed(), "Not redirected to Sign In page");
		System.err.println("User logged out from the application successfully");
	}

	@Given("user is on the Select Organization page")
	public void userIsOnTheSelectOrganizationPage() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("multiOrgUserEmail"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("multiOrgUserPassword"));
		reuse.performClickAction(login.getsignupbutton());
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement organizationPageHeader = wait.until(ExpectedConditions.visibilityOf(login.getOrganizationPageHeader()));
		assertTrue(organizationPageHeader.isDisplayed(), "Select Organization Page is not navigated");
	}

	@When("User selects an organization from the Organization Dropdown")
	public void userSelectsAnOrganizationFromTheOrganizationDropdown() {
		reuse.enterDataIntoFields(login.OrganizationDropdown(), props.getProperty("Organization"));
	}

	@And("User clicks on the Delete Organization Button")
	public void userClicksOnTheDeleteOrganizationButton() {
		reuse.performClickAction(login.deleteAccountBtn());
	}

	@And("User confirms the organization deletion toast message")
	public void userConfirmsTheOrganizationDeletionToastMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement deleteOrganizationConfirmationCard = wait.until(ExpectedConditions
				.visibilityOf(login.deleteAccountConfirmationToast()));
		assertTrue(deleteOrganizationConfirmationCard.isDisplayed(),
				"Expected organization deletion confirmation toast, but it was not displayed");
		reuse.performClickAction(login.deleteAccountConfirmBtn());
	}

	@Then("Verify user cannot delete the organization")
	public void verifyUserCannotDeleteTheOrganization() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement deleteOrganizationErrorCard = wait.until(ExpectedConditions
				.visibilityOf(login.deleteErrorMessage()));
		assertTrue(deleteOrganizationErrorCard.isDisplayed(),
				"Expected organization deletion Error toast Card, but it was not displayed");
		String actualToast = deleteOrganizationErrorCard.getAttribute("text");
		String expectedToast = "The account still has organization. Before deleting the account, you must manually remove organization after logging firstly.";
		assertEquals(expectedToast, actualToast, "Error message mismatch !");
		reuse.performClickAction(login.deleteErrorOkButton());
	}

	@And("User cancel the organization deletion toast message")
	public void userCancelTheOrganizationDeletionToastMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement deleteOrganizationConfirmationCard = wait.until(ExpectedConditions
				.visibilityOf(login.deleteAccountConfirmationToast()));
		assertTrue(deleteOrganizationConfirmationCard.isDisplayed(),
				"Expected organization deletion confirmation toast," +
						" but it was not displayed");
		reuse.performClickAction(login.deleteAccountCancelBtn());
	}

	@Then("Verify the organization is not deleted")
	public void verifyTheOrganizationIsNotDeleted() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement organizationPageHeader = wait.until(ExpectedConditions
				.visibilityOf(login.getOrganizationPageHeader()));
		assertTrue(organizationPageHeader.isDisplayed(),
				"Select Organization Page is not navigated");
		reuse.performClickAction(login.enterBtn());
		WebElement dashboardPage = wait.until(ExpectedConditions
				.visibilityOf(login.dashboardHeader()));
		assertTrue(dashboardPage.isDisplayed(),
				"Expected: User should be navigated to the Dashboard." +
						" Actual: Dashboard is not displayed.");
	}

	@And("Verify logout is successful")
	public void verifyLogoutIsSuccessful() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));

		reuse.performClickAction(login.getSetupButton());

		WebElement setupPageTitle = wait.until(ExpectedConditions
				.visibilityOf(login.getSetupPageTittle()));

		assertTrue(setupPageTitle.isDisplayed(),
				"Setup page title is not displayed");

		WebElement subscriptionStatusMessage = wait.until(
				ExpectedConditions.visibilityOf(login.getSubscriptionStatus())
		);
		assertTrue(
				subscriptionStatusMessage.isDisplayed(),
				"Expected: Subscription status message should be displayed. Actual: It was not displayed."
		);

		String actualStatusText = subscriptionStatusMessage.getAttribute("text");
		String expectedStatusText = "Permanent";

		assertTrue(
				actualStatusText.contains(expectedStatusText),
				"Subscription status mismatch! Expected: " + expectedStatusText + " but found: " + actualStatusText
		);

		reuse.performClickAction(login.getLogoutButton());

		WebElement logoutConfirmationToast = wait.until(ExpectedConditions
				.visibilityOf(login.getLogoutConfirmationToast()));
		assertTrue(logoutConfirmationToast.isDisplayed(),
				"Logout confirmation toast is not displayed");

		reuse.performClickAction(login.LogoutConfirmButton());

		WebElement signInPageConfirmationText = wait.until(ExpectedConditions
				.visibilityOf(login.signInPageConfirmationText()));
		assertTrue(signInPageConfirmationText.isDisplayed(),
				"Sign-in page confirmation is not displayed");

		System.err.println("User logged out from the application successfully");
	}

	@Given("Enters invalid Email & Password")
	public void entersInvalidEmailPassword() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("TC08Email"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("TC08Password"));
	}

	@Then("Validate login is unsuccessful")
	public void validateLoginIsUnsuccessful() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(
				login.getIncorrectAuthToastMessage()));
		String actualToast = toast.getAttribute("text");
		String expectedToast = "Incorrect authentication credentials.";
		assertEquals(expectedToast, actualToast, "Toast message mismatch!");
		System.err.println("login is unsuccessful");
	}

	@Given("Enter valid Email and Password for the new feature guide display scenario")
	public void enterValidEmailAndPasswordForTheNewFeatureGuideDisplayScenario() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("TC09Email"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("TC09Password"));
	}

	@Then("Verify new feature guide is displayed")
	public void verifyNewFeatureGuideIsDisplayed() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement newFeatureGuide = wait.until(ExpectedConditions.visibilityOf(login.newFeatureToast()));
		assertTrue(newFeatureGuide.isDisplayed(), "New feature toast guide is not displayed");
	}

	@Given("Enters subscribed user Email & Password")
	public void entersSubscribedUserEmailPassword() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("subscribedUserEmail"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("subscribedUserPassword"));
	}

	@And("Select an subscribed organization from the Organization Dropdown")
	public void selectAnSubscribedOrganizationFromTheOrganizationDropdown() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement organizationPageHeader = wait.until(
				ExpectedConditions.visibilityOf(login.getOrganizationPageHeader()));
		assertTrue(organizationPageHeader.isDisplayed(),
				"Select Organization Page is not navigated");
		reuse.enterDataIntoFields(login.OrganizationDropdown(), props.getProperty("subscribedOrganization"));
	}

	@Then("Validate if Version Release Guide is not displayed")
	public void validateIfVersionReleaseGuideIsNotDisplayed() {
		assertFalse(
				login.isNewFeatureToastDisplayed(),
				"Expected: Version Release Guide should not be displayed. Actual: It is visible."
		);
	}

	@Given("Click on Forgot Password link")
	public void clickOnForgotPasswordLink() {
		reuse.performClickAction(login.forgotPasswordBtn());
	}

	@And("Verify user is redirected to the Forgot Password page")
	public void verifyUserIsRedirectedToTheForgotPasswordPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement forgotPasswordPage = wait.until(ExpectedConditions.visibilityOf(login.forgotPasswordHeader()));
		assertTrue(forgotPasswordPage.isDisplayed(), "Not redirected to Forgot Password page");
	}

	@When("User enters a valid email to reset the password")
	public void userEntersAValidEmailToResetThePassword() {
		reuse.validateNavigation(wait, login.emailField());
		reuse.enterDataIntoFields(login.emailField(), props.getProperty("TC13Email"));
	}

	@And("Clicks on Send Link button")
	public void clicksOnSendLinkButton() {
		reuse.performClickAction(login.sendLinkBtn());
	}

	@Then("Verify password reset email is sent successfully")
	public void verifyPasswordResetEmailIsSentSuccessfully() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(
				login.fetchPasswordRestToast()));
		String actualToast = toast.getAttribute("text");
		String expectedToast = "Reset password link sent to registered email successfully.";
		assertEquals(expectedToast, actualToast, "Toast message mismatch!");
		System.err.println("Reset password link sent to registered email successfully.");
	}

	@And("Click on Back to Sign In link")
	public void clickOnBackToSignInLink() {
		reuse.performClickAction(login.backToSignInBtn());
	}

	@And("Verify user is redirected to the Sign In page")
	public void verifyUserIsRedirectedToTheSignInPage() {
	}

	@When("User enters a invalid email to reset the password")
	public void userEntersAInvalidEmailToResetThePassword() {
		reuse.validateNavigation(wait, login.emailField());
		reuse.enterDataIntoFields(login.emailField(), "inValidEmail");
	}

	@Then("Verify alert message is displayed to enter a valid email")
	public void verifyAlertMessageIsDisplayedToEnterAValidEmail() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement toast = wait.until(ExpectedConditions
				.visibilityOf(login.fetchEmailTextError()));
		String actualToast = toast.getText();
		String expectedToast = "Please Enter valid Email.";
		assertEquals(expectedToast, actualToast, "Toast message mismatch!");
		System.err.println("Cannot send reset password mail for invalid email ID");
	}

	@When("User enters an unregistered email")
	public void userEntersAnUnregisteredEmail() {
		reuse.validateNavigation(wait, login.emailField());
		reuse.enterDataIntoFields(login.emailField(), props.getProperty("unregisteredEmail"));
	}

	@Then("Verify User doesn't exist alert toast is displayed")
	public void verifyUserDoesnTExistAlertToastIsDisplayed() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(
				login.fetchUserNotExistToast()));
		String actualToast = toast.getAttribute("text");
		String expectedToast = "User does not exist.";
		assertEquals(expectedToast, actualToast, "Toast message mismatch!");
		System.err.println("Cannot send reset password mail for registered email ID");
	}

	@And("Verify redirection to the Sign In page from forgot password page")
	public void verifyRedirectionToTheSignInPageFromForgotPasswordPage() {
		WebElement signInPageConfirmationText = wait.until(ExpectedConditions.visibilityOf(login.signInPageConfirmationText()));
		assertTrue(signInPageConfirmationText.isDisplayed(), "Not redirected to Sign In page");
		System.err.println("Redirected to Sign In page");
	}

	////Sign Up:

	@Given("Click on Sign Up link")
	public void clickOnSignUpLink() {
		reuse.performClickAction(login.signUpLinkText());
	}

	@And("Verify redirection to Sign Up page")
	public void verifyRedirectionToSignUpPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement signUpPage = wait.until(ExpectedConditions.visibilityOf(login.fetchSignUpHeader()));
		assertTrue(signUpPage.isDisplayed(), "Not redirected to signUp page");
	}

	@When("Enter valid details in Sign Up fields")
	public void enterValidDetailsInSignUpFields() {
		reuse.validateNavigation(wait, login.signUpFirstName());
		reuse.enterDataIntoFields(login.signUpFirstName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpLastName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpEmail(), RandomStringUtils.randomAlphabetic(6)+"@ngteco.com");
		String Password=RandomStringUtils.randomAlphabetic(4)+"@321";
		reuse.enterDataIntoFields(login.signUpPassword(),Password);
		reuse.performClickAction(login.signUpPasswordEyeToggle());
		reuse.enterDataIntoFields(login.signUpConfirmPassword(),Password);
		reuse.performClickAction(login.signUpConfirmPasswordEyeToggle());
	}

	@And("Accept agreement & privacy policy checkbox")
	public void acceptAgreementPrivacyPolicyCheckbox() {
		reuse.selectCheckbox(login.userAgreementCheckBox());
		reuse.selectCheckbox(login.privacyPolicyCheckBox());
	}

	@And("Click Sign Up button")
	public void clickSignUpButton() {
		reuse.performClickAction(login.signUpBtn());
	}

	@Then("Verify redirection from Sign Up page to Sign In page")
	public void verifyRedirectionFromSignUpPageToSignInPage() {
		WebElement signInPageConfirmationText = wait.until(ExpectedConditions.visibilityOf(login.signInPageConfirmationText()));
		assertTrue(signInPageConfirmationText.isDisplayed(), "Not redirected to Sign In page");
		System.err.println("Redirected to Sign In page");
	}

	@When("Enter valid Sign Up details with a registered email")
	public void enterValidSignUpDetailsWithARegisteredEmail() {
		reuse.validateNavigation(wait, login.signUpFirstName());
		reuse.enterDataIntoFields(login.signUpFirstName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpLastName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpEmail(), props.getProperty("subscribedUserEmail"));
		String Password=RandomStringUtils.randomAlphabetic(4)+"SRI@321";
		reuse.enterDataIntoFields(login.signUpPassword(),Password);
		reuse.performClickAction(login.signUpPasswordEyeToggle());
		reuse.enterDataIntoFields(login.signUpConfirmPassword(),Password);
		reuse.performClickAction(login.signUpConfirmPasswordEyeToggle());
	}

	@And("Scroll to the bottom of the page")
	public void scrollToTheBottomOfThePage() {
		reuse.scrollToFindElement(driver, login.signInLinkText(), "down");
	}

	@Then("Verify User already exists toast is displayed")
	public void verifyUserAlreadyExistsToastIsDisplayed() {
	}

	@And("Click on Sign In link")
	public void clickOnSignInLink() {
		reuse.performClickAction(login.signInLinkText());
	}

	@And("Scroll to the bottom")
	public void scrollToTheBottom() {
		reuse.scrollToFindElement(driver, login.signInLinkText(), "down");
	}

	@Then("Validate mandatory field error message")
	public void validateMandatoryFieldErrorMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement firstNameErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpFirstNameErrorText()));
		String firstNameErrorMsg = firstNameErrorElement.getAttribute("text");

		WebElement lastNameErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpLastNameErrorText()));
		String lastNameErrorMsg = lastNameErrorElement.getAttribute("text");

		WebElement emailErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpEmailErrorText()));
		String emailErrorMsg = emailErrorElement.getAttribute("text");

		WebElement passwordErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpPasswordErrorText()));
		String passwordErrorMsg = passwordErrorElement.getAttribute("text");

		WebElement confirmPasswordErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpConfirmPasswordErrorText()));
		String confirmPasswordErrorMsg = confirmPasswordErrorElement.getAttribute("text");

		assertEquals("This field is required!", firstNameErrorMsg, "First Name error mismatch!");
		assertEquals("This field is required!", lastNameErrorMsg, "Last Name error mismatch!");
		assertEquals("Email is required!", emailErrorMsg, "Email error mismatch!");
		assertEquals("This field is required!", passwordErrorMsg, "Password error mismatch!");
		assertEquals("This field is required!", confirmPasswordErrorMsg, "Confirm Password error mismatch!");

		System.err.println("Cannot login without selecting an organization");
	}

	@And("Enter invalid email")
	public void enterInvalidEmail() {
		reuse.validateNavigation(wait, login.signUpFirstName());
		reuse.enterDataIntoFields(login.signUpFirstName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpLastName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpEmail(), RandomStringUtils.randomAlphabetic(7));
		String Password=RandomStringUtils.randomAlphabetic(4)+"@321";
		reuse.enterDataIntoFields(login.signUpPassword(),Password);
		reuse.performClickAction(login.signUpPasswordEyeToggle());
		reuse.enterDataIntoFields(login.signUpConfirmPassword(),Password);
		reuse.performClickAction(login.signUpConfirmPasswordEyeToggle());
	}

	@Then("Validate invalid email error message")
	public void validateInvalidEmailErrorMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement emailErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpEmailErrorText()));
		String emailErrorMsg = emailErrorElement.getAttribute("text");

		assertEquals("Please Enter valid Email.", emailErrorMsg, "Email error mismatch!");

		System.err.println("Cannot login without selecting an organization");
	}

	@And("Enter password not matching criteria")
	public void enterPasswordNotMatchingCriteria() {
		reuse.validateNavigation(wait, login.signUpFirstName());
		reuse.enterDataIntoFields(login.signUpFirstName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpLastName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpEmail(), RandomStringUtils.randomAlphabetic(7)+"@ngteco.com");
		String Password=RandomStringUtils.randomAlphabetic(7);
		reuse.enterDataIntoFields(login.signUpPassword(),Password);
		reuse.performClickAction(login.signUpPasswordEyeToggle());
		reuse.enterDataIntoFields(login.signUpConfirmPassword(),Password);
		reuse.performClickAction(login.signUpConfirmPasswordEyeToggle());
	}

	@Then("Validate invalid password pattern error message")
	public void validateInvalidPasswordPatternErrorMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement passwordErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpPasswordErrorText()));
		String passwordErrorMsg = passwordErrorElement.getAttribute("text");

		assertEquals("Password pattern is invalid", passwordErrorMsg, "Password error mismatch!");

		System.err.println("Cannot login without selecting an organization");
	}

	@And("Enter a password that does not meet the minimum length requirement")
	public void enterAPasswordThatDoesNotMeetTheMinimumLengthRequirement() {
		reuse.validateNavigation(wait, login.signUpFirstName());
		reuse.enterDataIntoFields(login.signUpFirstName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpLastName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpEmail(), RandomStringUtils.randomAlphabetic(7)+"@ngteco.com");
		String Password=RandomStringUtils.randomAlphabetic(2);
		reuse.enterDataIntoFields(login.signUpPassword(),Password);
		reuse.performClickAction(login.signUpPasswordEyeToggle());
		reuse.enterDataIntoFields(login.signUpConfirmPassword(),Password);
		reuse.performClickAction(login.signUpConfirmPasswordEyeToggle());
	}

	@Then("Verify the password length validation error message")
	public void verifyThePasswordLengthValidationErrorMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement passwordErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpPasswordErrorText()));
		String passwordErrorMsg = passwordErrorElement.getAttribute("text");
		String expectedErrorMsg="The password must be at least six digits and must contain numbers, large letters, lowercase, and special symbols";

		assertEquals(expectedErrorMsg, passwordErrorMsg, "Password error mismatch!");

		System.err.println("Cannot login without selecting an organization");
	}

	@And("Enter different confirm password")
	public void enterDifferentConfirmPassword() {
		reuse.validateNavigation(wait, login.signUpFirstName());
		reuse.enterDataIntoFields(login.signUpFirstName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpLastName(), RandomStringUtils.randomAlphabetic(7));
		reuse.enterDataIntoFields(login.signUpEmail(), RandomStringUtils.randomAlphabetic(7)+"@ngteco.com");
		String Password=RandomStringUtils.randomAlphabetic(4)+"@123#";
		reuse.enterDataIntoFields(login.signUpPassword(),Password);
		reuse.performClickAction(login.signUpPasswordEyeToggle());
		reuse.enterDataIntoFields(login.signUpConfirmPassword(),RandomStringUtils.randomAlphabetic(7));
		reuse.performClickAction(login.signUpConfirmPasswordEyeToggle());
	}

	@Then("Validate password mismatch error message")
	public void validatePasswordMismatchErrorMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement confirmPasswordErrorElement = wait.until(
				ExpectedConditions.visibilityOf(login.signUpConfirmPasswordErrorText()));
		String confirmPasswordErrorMsg = confirmPasswordErrorElement.getAttribute("text");

		assertEquals("Password didn't match.", confirmPasswordErrorMsg, "Confirm Password error mismatch!");

		System.err.println("Cannot login without selecting an organization");
	}

	@Given("Click the switch language dropdown")
	public void clickTheSwitchLanguageDropdown() {
		reuse.performClickAction(login.switchLanguageDropDown());
	}

	@When("select a language")
	public void selectALanguage() {
		reuse.performClickAction(login.chineseLanguage());
	}

	@Then("verify the language is changed")
	public void verifyTheLanguageIsChanged() {
	}

	@Given("Enter valid employee email and password")
	public void enterValidEmployeeEmailAndPassword() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("employeeEmail"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("employeePassword"));
	}

	@Given("Enter resigned employee email and password")
	public void enterResignedEmployeeEmailAndPassword() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("resignedEmpEmail"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("resignedEmpPassword"));
	}

	@And("Select the organization where the employee has resigned")
	public void selectTheOrganizationWhereTheEmployeeHasResigned() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement organizationPageHeader = wait.until(
				ExpectedConditions.visibilityOf(login.getOrganizationPageHeader()));
		assertTrue(organizationPageHeader.isDisplayed(),
				"Select Organization Page is not navigated");
		reuse.enterDataIntoFields(login.OrganizationDropdown(), props.getProperty("resignedEmpOrganization"));
		reuse.performClickAction(login.organizationEnterBtn());
	}

	@Then("Verify login fails for a resigned organization")
	public void verifyLoginFailsForAResignedOrganization() {
		List<WebElement> calenderPageList = driver.findElements(login.calenderTittleLocator());

		assertTrue(calenderPageList.isEmpty(),
				"Expected: User should not be navigated to the Calendar Page. " +
						"Actual: Calendar Page is displayed.");

		System.err.println("The account status is not active, pls contact administrator.");
	}

	@And("Select employee role")
	public void selectEmployeeRole() {
		reuse.performClickAction(login.employeeRole());
	}

	@And("Select Admin role")
	public void selectAdminRole() {
		reuse.performClickAction(login.adminRole());
	}

	@And("Select organization if shown")
	public void selectOrganizationIfShown() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement organizationPageHeader = wait.until(
				ExpectedConditions.visibilityOf(login.getOrganizationPageHeader()));
		assertTrue(organizationPageHeader.isDisplayed(),
				"Select Organization Page is not navigated");
		reuse.enterDataIntoFields(login.OrganizationDropdown(), props.getProperty("employeeOrganization"));
		reuse.performClickAction(login.organizationEnterBtn());
	}

	@Then("Verify successful login")
	public void verifySuccessfulLogin() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement calenderPage = wait.until(ExpectedConditions
				.visibilityOf(login.calenderTittle()));

		assertTrue(calenderPage.isDisplayed(),
				"Expected: User should be navigated to the Calender Page." +
						" Actual: Calender Page is not displayed.");

		System.err.println("Employee has logged in Successfully");
	}
	@Then("verify if login failed because of the wrong role.")
	public void verifyIfLoginFailedBecauseOfTheWrongRole() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		List<WebElement> calenderPageList = driver.findElements(login.calenderTittleLocator());

		assertTrue(calenderPageList.isEmpty(),
				"Expected: User should not be navigated to the Calendar Page. " +
						"Actual: Calendar Page is displayed.");

		System.err.println("Selected Role is not linked to your account. Please choose a valid Role.");
	}

	@Given("Enter email and password for an employee associated with a single org")
	public void enterEmailAndPasswordForAnEmployeeAssociatedWithASingleOrg() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("singleOrgEmpEmail"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("singleOrgEmpPassword"));
	}

	@Then("verify login happens directly without showing the organization selection page")
	public void verifyLoginHappensDirectlyWithoutShowingTheOrganizationSelectionPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		List<WebElement> organizationPageList = driver.findElements(login.organizationLocator());

		assertTrue(organizationPageList.isEmpty(),
				"Expected: employee with a single organization can log in without choosing an organization. " +
						"Actual: Organization Page is displayed.");

		System.err.println("Employee has logged in Successfully");

		WebElement calenderPage = wait.until(ExpectedConditions
				.visibilityOf(login.calenderTittle()));

		assertTrue(calenderPage.isDisplayed(),
				"Expected: User should be navigated to the Calender Page." +
						" Actual: Calender Page is not displayed.");

		System.err.println("Organization page skipped, navigated directly to Calendar page.");
	}

	@Given("Enter email and password for an employee associated with a multi org")
	public void enterEmailAndPasswordForAnEmployeeAssociatedWithAMultiOrg() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("multiOrgEmpEmail"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("multiOrgEmpPassword"));
	}

	@Then("Verify redirection to the Organization Selection page")
	public void verifyRedirectionToTheOrganizationSelectionPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		WebElement organizationPageHeader = wait.until(ExpectedConditions.visibilityOf(login.getOrganizationPageHeader()));
		assertTrue(organizationPageHeader.isDisplayed(), "Select Organization Page is not navigated");
	}

	@Then("verify mandatory field error")
	public void verifyMandatoryFieldError() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement toast = wait.until(ExpectedConditions
				.visibilityOf(login.fetchEmailTextError()));
		String actualToast = toast.getText();
		String expectedToast = "Please Enter valid Email.";
		assertEquals(expectedToast, actualToast, "Toast message mismatch!");
		System.err.println("Cannot send reset password mail for invalid email ID");
	}

	@And("Enter valid email")
	public void enterValidEmail() {
	}

	@Then("Verify password field mandatory error")
	public void verifyPasswordFieldMandatoryError() {
	}

	@And("Enter invalid email and password")
	public void enterInvalidEmailAndPassword() {
	}

	@Then("Verify invalid credentials error message")
	public void verifyInvalidCredentialsErrorMessage() {
	}

	@Given("Enter deleted employee email and password")
	public void enterDeletedEmployeeEmailAndPassword() {
		reuse.validateNavigation(wait, login.getemailid());
		reuse.enterDataIntoFields(login.getemailid(), props.getProperty("deletedEmpEmail"));
		reuse.enterDataIntoFields(login.getPasswordField(), props.getProperty("deletedEmpPassword"));
	}

////DashBoard:
	@Then("validate Present and Absent count in Today, This Week and This Month")
	public void validatePresentAndAbsentCountInTodayThisWeekAndThisMonth() {
		dashboard.today_txt().isDisplayed();
		dashboard.week_txt().isDisplayed();
		dashboard.month_txt().isDisplayed();
	}

	@Then("Validate user is able to see all the present day Attendance Records on clicking the See All link text")
	public void validateUserIsAbleToSeeAllThePresentDayAttendanceRecordsOnClickingTheSeeAllLinkText() {
		dashboard.device_see_all().click();
	}

	@Then("Validate user is able to see all the added device list with SN and Status details on clicking the See All link text under Device List")
	public void validateUserIsAbleToSeeAllTheAddedDeviceListWithSNAndStatusDetailsOnClickingTheSeeAllLinkTextUnderDeviceList() {
		dashboard.device_see_all().click();
		dashboard.device_list().isDisplayed();
	}

	@Then("Validate No  punch records text if no records are present in dashboard page")
	public void validateTextIfNoRecordsArePresentInDashboardPage(String arg0) {
		dashboard.empty_data().isDisplayed();
	}

	@Then("Validate No  Devices Available text if no records are present in dashboard page")
	public void validateNoDevicesAvailableTextIfNoRecordsArePresentInDashboardPage() {
	}

	@Then("Validate Attendance Record list when a person do punch for the present day and marked as resigned or deleted")
	public void validateAttendanceRecordListWhenAPersonDoPunchForThePresentDayAndMarkedAsResignedDeleted() {
	}

	@Then("Validate Attendance Record list when a person do punch for the present day marked as resigned and resumes resignation")
	public void validateAttendanceRecordListWhenAPersonDoPunchForThePresentDayMarkedAsResignedAndResumesResignation() {
	}

	@Then("Validate user is able to view the device list and images based on the device model.")
	public void validateUserIsAbleToViewTheDeviceListAndImagesBasedOnTheDeviceModel() {
		dashboard.deviceImage().isDisplayed();
		dashboard.txt_device_name().isDisplayed();
		dashboard.txt_site().isDisplayed();
	}

	@And("Click on Attendance")
	public void clickOnAttendance() {
		dashboard.Attendance().click();
	}

	@And("Navigate to Mend Attendance Punch")
	public void navigateToMendAttendancePunch() {
		attendance.MendAttendance().click();
	}

	@Then("Validate user is able to add the mend attendance punch by passing valid data")
	public void validateUserIsAbleToAddTheMendAttendancePunchByPassingValidData() {
		mendAttendance.AddMendAttendance().click();
		mendAttendance.Selectperson().click();
		WebElement recyclerView = driver.findElement(By.xpath	("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.TextView[1]\n"));
		recyclerView.click();
		WebElement Scoll = driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup"));
		System.out.println(driver.getPageSource());
		reuse.scrollUp(Scoll);
		mendAttendance.btn_confirm().click();
		mendAttendance.att_punch_date_et().click();
		mendAttendance.buttonok().click();
		mendAttendance.att_punch_time_et().click();
		mendAttendance.buttonok().click();
		mendAttendance.bt_save_user().click();
	}

	@Then("Click on Save")
	public void clickOnSave() {
		mendAttendance.bt_save_user().click();
	}

	@Then("Validate Select User is required.")
	public void validateSelectUserIsRequired() {
		mendAttendance.error_text_select_user().isDisplayed();
	}

	@Then("Validate The Punch is required")
	public void validateThePunchIsRequired() {
		mendAttendance.error_text_punch_date().isDisplayed();
	}

	@And("Select user and Click on Save")
	public void selectUserAndClickOnSave() {
		WebElement recyclerView = driver.findElement(By.xpath	("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.TextView[1]\n"));
		recyclerView.click();
		WebElement Scoll = driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup"));
		System.out.println(driver.getPageSource());
		reuse.scrollUp(Scoll);
		mendAttendance.btn_confirm().click();
		mendAttendance.bt_save_user().click();
	}

	@And("Select user mend att punch and Click on Save")
	public void selectUserMendAttPunchAndClickOnSave() {
		WebElement recyclerView = driver.findElement(By.xpath	("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.TextView[1]\n"));
		recyclerView.click();
		WebElement Scoll = driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup"));
		System.out.println(driver.getPageSource());
		reuse.scrollUp(Scoll);
		mendAttendance.btn_confirm().click();
		mendAttendance.att_punch_date_et().click();
		mendAttendance.buttonok().click();
		mendAttendance.bt_save_user().click();
	}

	@Then("Validate Punch Time is required")
	public void validatePunchTimeIsRequired() {
		mendAttendance.error_text_punch_time().isDisplayed();
	}

	@And("Select user by searching name")
	public void selectUserBySearchingName() {
		mendAttendance.search_bar().sendKeys("Iron Man1");
		mendAttendance.Selectelement().click();
		mendAttendance.btn_confirm().click();
	}

	@Then("pass the Set Mend Att Date and Time")
	public void passTheSetMendAttDateAndTime() {
		mendAttendance.att_punch_date_et().click();
		mendAttendance.buttonok().click();
		mendAttendance.att_punch_time_et().click();
		mendAttendance.buttonok().click();
		mendAttendance.bt_save_user().click();
	}

	@Then("Validate user is able to add the mend attendance punch by passing valid data and click on cancel")
	public void validateUserIsAbleToAddTheMendAttendancePunchByPassingValidDataAndClickOnCancel() {
		mendAttendance.AddMendAttendance().click();
		mendAttendance.Selectperson().click();
		WebElement recyclerView = driver.findElement(By.xpath	("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.TextView[1]\n"));
		recyclerView.click();
		WebElement Scoll = driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup"));
		System.out.println(driver.getPageSource());
		reuse.scrollUp(Scoll);
		mendAttendance.btn_confirm().click();
		mendAttendance.att_punch_date_et().click();
		mendAttendance.buttonok().click();
		mendAttendance.att_punch_time_et().click();
		mendAttendance.buttonok().click();
		mendAttendance.bt_cancel_user().click();
	}

	@Then("Set Mend Att Punch Time Manually")
	public void setMendAttPunchTimeManually() {
		mendAttendance.Keyboard().click();
		mendAttendance.buttonok().click();
		mendAttendance.bt_save_user().click();
	}

	@Then("pass invalid time in Set Mend Att Punch Time Manually")
	public void passInvalidTimeInSetMendAttPunchTimeManually() {
		mendAttendance.Keyboard().click();
		mendAttendance.inputhour().sendKeys("25");
		mendAttendance.buttonok().click();
	}

	@Then("Validate enter valid time error")
	public void validateEnterValidTimeError() {
		mendAttendance.validtimeerror().isDisplayed();
	}

	@Then("Click on Cancel")
	public void clickOnCancel() {
		mendAttendance.buttoncancel().click();
		mendAttendance.MendAttendancepage().isDisplayed();
	}

	@And("Click on Back Arrow")
	public void clickOnBackArrow() {
		mendAttendance.BackArrow().click();
	}

	@Then("Validate user is navigated to Attendance Page")
	public void validateUserIsNavigatedToAttendancePage() {
		mendAttendance.attendencePage().isDisplayed();
	}

	@And("Click on More Content")
	public void clickOnMoreContent() {
		mendAttendance.MoreContent().click();
	}

	@And("Click on Edit Record and Update the data")
	public void clickOnEditRecord_and_update_the_data() {
		mendAttendance.EditRecord().click();
		mendAttendance.UpdateTime().click();
		mendAttendance.buttonok().click();
	}

	@And("Click on Edit Record")
	public void clickOnEditRecord() {
		mendAttendance.EditRecord().click();
	}

	@And("Click on Delete Record")
	public void clickOnDeleteRecord() {
		mendAttendance.delete_record().click();
	}

	@Then("Click on Confirm Delete")
	public void clickOnConfirmdelete() {
		mendAttendance.ConfirmDelete().click();
	}

	@Then("Click on Cancel Delete")
	public void clickOnCancelDelete() {
		mendAttendance.CancelDelete().click();
		mendAttendance.MendAttendancepage().isDisplayed();
	}

	@And("Click on Filter")
	public void clickOnFilter() {
		mendAttendance.Filterlist().click();
		mendAttendance.FilterClear().click();
		mendAttendance.FilterApply().click();
		mendAttendance.Selectbothdateserror().isDisplayed();
	}

	@Then("Clear the data and apply")
	public void clearTheDataAndApply() {
		mendAttendance.FilterClear().click();
		mendAttendance.FilterApply().click();
	}

	@Then("Validate Error message")
	public void validateErrorMessage() {
		mendAttendance.Selectbothdateserror().isDisplayed();
	}

	@And("Select the Start Date and END Date")
	public void selectTheStartDateAndENDDate() {
		mendAttendance.SelectStartDate().click();
		mendAttendance.buttonok().click();
		mendAttendance.SelectEndDate().click();
		mendAttendance.buttonok().click();
		mendAttendance.FilterApply().click();

	}

	@Then("validate No records present in applied filter")
	public void validateNoRecordsPresentInAppliedFilter() {
		mendAttendance.EmptyDate().isDisplayed();
	}

	@Then("Navigate to Timesheet Page")
	public void navigateToTimesheetPage() {
		attendance.Timesheet().click();
	}

	@And("Click on Add Timesheet")
	public void clickOnAddTimesheet() {
		timesheet.AddTimesheet().click();

	}

	@And("add Normal timesheet by passing valid data without break time")
	public void addNormalTimesheetByPassingValidDataWithoutBreakTime() {
		timesheet.TimesheetName().sendKeys("Normal Timesheet");
		timesheet.btn_break_time().click();
		timesheet.error_text_statistic_rule_mode().click();
		timesheet.bt_save_user().click();
	}

//	#quick Setting


	@Then("click on quick setting and try to switch to second step")
	public void clickonquicksettingandtrytoswitchtosecondstep() {
	dashboard.QuickSettingButton().click();
    quicksetting.skipStepBtn().click();
	}

	@Then("click on quick setting")
	public void clickonquicksetting() {
		dashboard.QuickSettingButton().click();

	}

	@Then("navigate to third step on add employee page")
	public void navigatetothirdsteponaddemployeepage() {
		quicksetting.skipStepBtn().click();
		quicksetting.skipStepBtn().click();

	}
	@And("Give existing person name in the search field")
	public void Giveexistingpersonnameinthesearchfield() {

		quicksetting.personInputSearchField().sendKeys("Natasha Romanoff");
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/tv_name")).isDisplayed();

		System.out.println("Person fetched successfully");
	}
	private String randomFirstName;
	@And("add the employee")
	public void addtheemployee() throws InterruptedException {

		quicksetting.addEmployeeBtn().click();
		quicksetting.personId().sendKeys(RandomStringUtils.randomNumeric(5));
		quicksetting.personDepartmentDropdown().click();

		wait.until(ExpectedConditions
				.visibilityOf(quicksetting.defaultDeptRadioButton()));
		quicksetting.defaultDeptRadioButton().click();
//		Thread.sleep(2000);
		quicksetting.deptConfirmBtn().click();
//		quicksetting.personFirstName().sendKeys(RandomStringUtils.randomNumeric(5));

		randomFirstName = RandomStringUtils.randomNumeric(5);
		quicksetting.personFirstName().sendKeys(randomFirstName);

		quicksetting.personLastName().sendKeys(RandomStringUtils.randomNumeric(5));
		quicksetting.personSaveBtn().click();

		driver.navigate().back();


	}

	@And ("try to add an employee with existing emp id")
	public void trytoaddanemployeewithexistingempid(){
		quicksetting.addEmployeeBtn().click();
		quicksetting.personId().sendKeys("EMP006");

		quicksetting.personDepartmentDropdown().click();

		wait.until(ExpectedConditions
				.visibilityOf(quicksetting.defaultDeptRadioButton()));
		quicksetting.defaultDeptRadioButton().click();
//		Thread.sleep(2000);
		quicksetting.deptConfirmBtn().click();
//		quicksetting.personFirstName().sendKeys(RandomStringUtils.randomNumeric(5));

		randomFirstName = RandomStringUtils.randomNumeric(5);
		quicksetting.personFirstName().sendKeys(randomFirstName);

		quicksetting.personLastName().sendKeys(RandomStringUtils.randomNumeric(5));
		quicksetting.personSaveBtn().click();


	}

	@Then ("verify the error message for existing emp id")
	public void verifytheerrormessageforexistingempid() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		String toastText = wait.until(d ->
				d.findElement(By.xpath("//android.widget.Toast[1]")).getAttribute("name")
		);
		assertEquals("Employee code already exist.", toastText);

	}


	@And("check the added employee")
	public void checktheaddedemployee() {

		quicksetting.personInputSearchField().sendKeys(randomFirstName);
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/tv_name")).isDisplayed();
		System.out.println("Person fetched successfully");

	}


	@And("add the employee with invalid data")
	public void addtheemployeewithinvaliddata() {

		quicksetting.addEmployeeBtn().click();
		quicksetting.personSaveBtn().click();

		driver.findElement(By.id("com.ngteco.ngtecooffice:id/error_text_person_id")).isDisplayed();

		quicksetting.personId().sendKeys(RandomStringUtils.randomNumeric(15));
		quicksetting.personSaveBtn().click();

	}

	@Then("verify the error message")
	public void verifytheerrormessage() {
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/error_text_person_id")).isDisplayed();
	}

	@And("click on close button")
	public void clickonclosebutton() {
		quicksetting.closeBtn().click();
	}

	@And("user is on dashboard")
	public void userisondashboard() {
		login.dashboardHeader().isDisplayed();
	}


	@And ("try to add an employee using cancel button")
	public void trytoaddanemployeeusingcancelbutton(){

		quicksetting.addEmployeeBtn().click();
		quicksetting.personId().sendKeys(RandomStringUtils.randomNumeric(5));
		quicksetting.personDepartmentDropdown().click();

		wait.until(ExpectedConditions
				.visibilityOf(quicksetting.defaultDeptRadioButton()));
		quicksetting.defaultDeptRadioButton().click();
//		Thread.sleep(2000);
		quicksetting.deptConfirmBtn().click();
//		quicksetting.personFirstName().sendKeys(RandomStringUtils.randomNumeric(5));

		randomFirstName = RandomStringUtils.randomNumeric(5);
		quicksetting.personFirstName().sendKeys(randomFirstName);

		quicksetting.personLastName().sendKeys(RandomStringUtils.randomNumeric(5));

		driver.navigate().back();
	}

	@Then("verify the new employee")
	public void verifythenewemployee() {
		wait.until(ExpectedConditions
				.visibilityOf(quicksetting.personInputSearchField()));
		quicksetting.personInputSearchField().sendKeys(randomFirstName);
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/empty_data")).isDisplayed();
		System.err.println("Person not created");

	}

	@And ("select one employee and click on next button")
	public void selectoneemployeeandclickonnextbutton(){


		driver.findElement(By.id("com.ngteco.ngtecooffice:id/employee_checkbox")).click();

		quicksetting.nextStepBtn().click();
		quicksetting.skipStepBtn().click();


	}

	@Then ("Verify that user is on schedule page")
	public void Verifythatuserisonschedulepage(){

		String scheduleMode= driver.findElement(By.id("com.ngteco.ngtecooffice:id/schedule_mode_edit_text")).getText();
		System.out.println("Here the gettext is "+scheduleMode);
//		Assert.assertEquals(scheduleMode, "Natasha Romanoff",
//				"Schedule mode text does not match expected value");

		assertEquals("Natasha Romanoff", scheduleMode);

	}

	@Then ("click on quick setting and try to switch to step five")
	public void clickonquicksettingandtrytoswitchtostepfive(){

		dashboard.QuickSettingButton().click();
		quicksetting.skipStepBtn().click();
		quicksetting.skipStepBtn().click();
		quicksetting.skipStepBtn().click();
		quicksetting.skipStepBtn().click();

	}

	@Then ("observe the error on the next move")
	public void observetheerroronthenextmove(){

		quicksetting.nextStepBtn().click();
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/error_text_schedule_mode")).isDisplayed();

	}

	@Then ("switch to the fourth step")
	public void switchtothefourthstep(){
		quicksetting.skipStepBtn().click();
		quicksetting.skipStepBtn().click();
		quicksetting.skipStepBtn().click();
	}

	@And ("add required timesheet")
	public void addrequiredtimesheet(){

    quicksetting.addTimesheetBtn().click();

	randomFirstName = RandomStringUtils.randomNumeric(5);
	timesheet.TimesheetName().sendKeys(randomFirstName);

		reuse.scrollToEnd("Know More About this?");

		timesheet.statistic_rule_mode_edit_text().click();
		timesheet.optionStaticRuleMode().click();
		timesheet.breakTimeToggle().click();
		quicksetting.personSaveBtn().click();

		wait.until(ExpectedConditions
				.visibilityOf(quicksetting.personInputSearchField()));
		quicksetting.personInputSearchField().sendKeys(randomFirstName);
		String S= driver.findElement(By.id("com.ngteco.ngtecooffice:id/name_input")).getText();

		assertEquals(randomFirstName,
				S);


		System.err.println("Timesheet fetched successfully");



	}

	@And ("add required timesheet with flexible timetable")
	public void addrequiredtimesheetwithflexibletimetable(){

		quicksetting.addTimesheetBtn().click();

		randomFirstName = RandomStringUtils.randomNumeric(5);
		timesheet.TimesheetName().sendKeys(randomFirstName);

		reuse.scrollVertical(  "Flexible");

		driver.findElement(By.id("com.ngteco.ngtecooffice:id/flexible_button")).click();

		reuse.scrollToEnd("Know More About this?");
		timesheet.statistic_rule_mode_edit_text().click();
		timesheet.optionStaticRuleMode().click();
		timesheet.breakTimeToggle().click();
		quicksetting.personSaveBtn().click();

		wait.until(ExpectedConditions
				.visibilityOf(quicksetting.personInputSearchField()));
		quicksetting.personInputSearchField().sendKeys(randomFirstName);
		String S= driver.findElement(By.id("com.ngteco.ngtecooffice:id/name_input")).getText();

		assertEquals(randomFirstName,
				S);


		System.err.println("Timesheet fetched successfully");
	}

	@And ("try to add timesheet with flexible timetable by passing invalid data")
	public void trytoaddtimesheetwithflexibletimetablebypassinginvaliddata() {

		quicksetting.addTimesheetBtn().click();
		reuse.scrollVertical(  "Flexible");
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/flexible_button")).click();

		reuse.scrollToEnd("Know More About this?");
		quicksetting.personSaveBtn().click();

		reuse.scrollToBeginning("Add Timesheet");
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/error_text_time_name")).isDisplayed();

	}

	@And ("add normal timesheet by invalid data")
	public void addnormaltimesheetbyinvaliddata(){

		quicksetting.addTimesheetBtn().click();
		reuse.scrollToEnd("Know More About this?");
		quicksetting.personSaveBtn().click();

		reuse.scrollToBeginning("Add Timesheet");
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/error_text_time_name")).isDisplayed();
	}
	@And ("verify field validations for timesheet")
	public void verifyfieldvalidationsfortimesheet(){

		quicksetting.addTimesheetBtn().click();
		randomFirstName = RandomStringUtils.randomNumeric(31);
		timesheet.TimesheetName().sendKeys(randomFirstName);

		driver.findElement(By.id("com.ngteco.ngtecooffice:id/error_text_time_name")).isDisplayed();

		randomFirstName = RandomStringUtils.randomNumeric(201);
		timesheet.Timesheetdescription().sendKeys(randomFirstName);

		driver.findElement(By.id("com.ngteco.ngtecooffice:id/error_text_time_description")).isDisplayed();
		reuse.scrollToEnd("Know More About this?");
		quicksetting.personSaveBtn().click();

		reuse.scrollToBeginning("Add Timesheet");
		driver.findElement(By.id("com.ngteco.ngtecooffice:id/error_text_time_name")).isDisplayed();
	}



}
