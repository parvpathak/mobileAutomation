package Utilities;

import static org.junit.Assert.assertTrue;

import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidStartScreenRecordingOptions;
import io.appium.java_client.android.GsmCallActions;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReusableMethods {
	private static AndroidDriver driver;
	private static JavascriptExecutor js;
	int speed=(int)(7500*2.625);
	private static WebDriverWait wait;
	private static String appPackage;

	public ReusableMethods(AndroidDriver driver) {
		ReusableMethods.driver=driver;
		js=(JavascriptExecutor)driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	
    private final By Popup_success_Message_Test    =             AppiumBy.androidUIAutomator("text(\"Request successfully\")");

    private final By Popup_OK_Button               =             AppiumBy.accessibilityId("OK");
    
    private final By PopupMessageTest              =             AppiumBy.xpath("//android.widget.TextView[@text=\"You have already applied for overtime in this period\"]");

    
  
    
	private static String appActivity;
	


	public static void clickElement(WebElement element,String string) {
		js.executeScript("mobile: clickGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId()));
		System.out.println("Clicked on "+string);
		ExtentCucumberAdapter.addTestStepLog("Clicked on "+string);
	}

	public void clickElementType2(WebElement element) {
		int x=(int)(element.getRect().getX()+element.getRect().getWidth()/2);
		int y=(int)(element.getRect().getY()+element.getRect().getHeight()/2);
		js.executeScript("mobile: clickGesture", ImmutableMap.of("x",x,"y",y));
	}

	public void clickElementType3(WebElement element) {
		int x=(int)(element.getRect().getX()+element.getRect().getWidth()/2);
		int y=(int)(element.getRect().getY()+element.getRect().getHeight()/2);
		js.executeScript("mobile : clickGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),"x",x,"y",y));
	}

	public void doubleClickElementType1(WebElement element) {
		js.executeScript("mobile : doubleClickGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId()));
	}

	public void doubeClickElementType2(WebElement element) {
		int x=(int)(element.getRect().getX()+element.getRect().getWidth()/2);
		int y=(int)(element.getRect().getY()+element.getRect().getHeight()/2);
		js.executeScript("mobile: doubleClickGesture", ImmutableMap.of("x",x,"y",y));
	}

	public void DragAndDrop1(WebElement dragElement,WebElement dropElemennt) {
		int x=(int)(dropElemennt.getRect().getX()+dropElemennt.getRect().getWidth()/2);
		int y=(int)(dropElemennt.getRect().getY()+dropElemennt.getRect().getHeight()/2);

		HashMap<String, Object> args = new HashMap<String,Object>();
		args.put("elementId", dragElement);
		args.put("endX", x);
		args.put("endY", y);
		js.executeScript("mobile : dragGesture", args);
	}

	public void DragAndDrop2(WebElement dragElement,WebElement dropElemennt) {
		int startX=(int)(dragElement.getRect().getX()+dragElement.getRect().getWidth()/2);
		int startY=(int)(dragElement.getRect().getY()+dragElement.getRect().getHeight()/2);

		int endX=(int)(dropElemennt.getRect().getX()+dropElemennt.getRect().getWidth()/2);
		int endY=(int)(dropElemennt.getRect().getY()+dropElemennt.getRect().getHeight()/2);
		js.executeScript("mobile : dragGesture", ImmutableMap.of("startX",startX,"startY",startY,"endX",endX,"endY",endY));
	}

	public void DragAndDrop3(WebElement dragElement,WebElement dropElemennt) {
		int endX=(int)(dropElemennt.getRect().getX()+dropElemennt.getRect().getWidth()/2);
		int endY=(int)(dropElemennt.getRect().getY()+dropElemennt.getRect().getHeight()/2);
		js.executeScript("mobile : dragGesture", ImmutableMap.of("elementId",((RemoteWebElement)dragElement).getId(),"endX",endX,"endY",endY));
	}


	public void FlingRight(WebElement element) {
		js.executeScript("mobile : flingGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
				"direction","right",
				"speed",speed));
	}

	public void FlingLeft(WebElement element) {
		js.executeScript("mobile : flingGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
				"direction","left",
				"speed",speed));
	}

	public void FlingRightMultipleTime(WebElement element) {
		for(int i=0;i<5;i++) {
			js.executeScript("mobile : flingGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
					"direction","right",
					"speed",speed));
		}
	}


	public void FlingLeftMultipleTime(WebElement element) {
		for(int i=0;i<5;i++) {
			js.executeScript("mobile : flingGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
					"direction","left",
					"speed",speed));
		}
	}

	public void FlingUp(WebElement element) {
		js.executeScript("mobile : flingGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
				"direction","up",
				"speed",speed));
	}

	public void Flingdown(WebElement element) {
		js.executeScript("mobile : flingGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
				"direction","down",
				"speed",speed));
	}

	public void longClickElementType1(WebElement element) {
		js.executeScript("mobile : longClickGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId()));
	}

	public void longClickElementType2(WebElement element) {
		int x=(int)(element.getRect().getX()+element.getRect().getWidth()/2);
		int y=(int)(element.getRect().getY()+element.getRect().getHeight()/2);
		js.executeScript("mobile: longClickGesture", ImmutableMap.of("x",x,"y",y));
	}

	public void longClickElementType3(WebElement element) {
		int x=(int)(element.getRect().getX()+element.getRect().getWidth()/2);
		int y=(int)(element.getRect().getY()+element.getRect().getHeight()/2);
		js.executeScript("mobile : longClickGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),"x",x,"y",y,"duration","2000"));
	}

	public void pinchOpen(WebElement element) {
		js.executeScript("mobile : pinchOpenGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),"percent",0.70));
	}

	public void pinchClose(WebElement element) {
		js.executeScript("mobile : pinchCloseGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),"percent",0.70));
	}

	public void pinchOpen1(WebElement element) {
		js.executeScript("mobile: pinchOpenGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
				"left",241,
				"top",641,
				"width",931,
				"height",1531,
				"speed",speed,
				"percent",0.75
				));	}

	public void pinchClose1(WebElement element) {
		js.executeScript("mobile: pinchCloseGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
				"left",241,
				"top",641,
				"width",931,
				"height",1531,
				"speed",speed,
				"percent",0.75
				));	
	}

	public void scrollDown(WebElement element) {
		speed=(int)(5000*2.625);
		js.executeScript("mobile: scrollGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
				"direction","down",
				"percent",1.0,
				"speed",speed
				));
	}

	public void scrollUp(WebElement element) {
		speed=(int)(5000*2.625);
		js.executeScript("mobile: scrollGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
				"direction","down",
				"percent",1.0,
				"speed",speed
				));
	}
//public void scrollUp(WebElement element) {
//	// ensure js is initialized:
//	JavascriptExecutor js = (JavascriptExecutor) driver;
//
//	Map<String, Object> params = new HashMap<>();
//	params.put("elementId", ((RemoteWebElement) element).getId());
//	params.put("direction", "up");           // try "up" and if that does nothing try "down"
//	params.put("percent", 0.7);              // 0.3 - 0.9 is a sensible range
//	params.put("speed", 1000);               // try 200-1500 first
//
//	js.executeScript("mobile: scrollGesture", params);
//}


	public void scrollHorizontal(String text) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).setAsHorizontalList()"+".scrollIntoView(new UiSelector().text(\""+text+"\"))"));
	}

	public static void scrollVertical(String text) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).setAsVerticalList()"+".scrollIntoView(new UiSelector().text(\""+text+"\"))"));
	}

	public void scrollToEnd(String text) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(50)"));
	}

	public void scrollToBeginning(String text) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollToBeginning(50)"));
	}

	public void scrollBySwipe(String text) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).setMaxSearchSwipes(2)"+".scrollIntoView(new UiSelector().text(\""+text+"\"))"));
	}

	public static void getAppPackage() {
		 appPackage = driver.getCurrentPackage();
		 System.out.println(appPackage);
	}

	public static String getAppActivity() {
		 appActivity = driver.currentActivity();
		return appActivity;
	}

	public void getBatteryInfo() {
		/*
	     driver.getBatteryInfo();
	     driver.getBatteryInfo().getLevel();
	     driver.getBatteryInfo().getStatus();

	     //Set Battery level using ADB
	      adb shell dumpsys battery set level <value>

	         //Set Battery Status using adb
	          adb shell dumpsys battery set status <n>
	          1 : unknown
	          2 : charging
	          3 : discharging
	          4 : not charging
	          5 : fully charged
		 */
		System.out.println(driver.getBatteryInfo());
		System.out.println(driver.getBatteryInfo().getLevel());
		System.out.println(driver.getBatteryInfo().getState());

		Wait<AndroidDriver> wait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.visibilityOf(null));


	}

	public void setBatteryLevel() throws IOException {
		Runtime.getRuntime().exec("adb shell dumpsys battery set level 100");
	}

	public void setBatteryState() throws IOException {
		Runtime.getRuntime().exec("adb shell dumpsys battery set state 4");
	}

	public void contextHandle(String context) {
		Set<String> cont = driver.getContextHandles();
		for (String oriContext : cont) {
			if(oriContext.contains(context)) {
				driver.context(oriContext);
				System.out.println(oriContext);
				break;
			}
		}
	}

	public void toActivateApp(String appPackage) {
		driver.activateApp(appPackage);
	}

	public void runAppBackground(String appPackage) {
		driver.runAppInBackground(Duration.ofSeconds(10));
		System.out.println("App is running in Background");
	}

	public static void terminateApp(String appPackage) {
		driver.terminateApp(appPackage);
		System.out.println("App is terminated");
		ExtentCucumberAdapter.addTestStepLog("App is terminated");
	}

	public void removeApp(String appPackage) {
		driver.removeApp(appPackage);
		System.out.println("App successfully Removed/Uninstalled");
	}

	public void simulateNetwork(String network) {
		driver.execute("mobile: networkSpeed",ImmutableMap.of("speed",network));
	}

	public void openNotification() {
		driver.openNotifications();
	}

	public void ReceiveCall(String number) {
		driver.makeGsmCall(number, GsmCallActions.CALL);
	}

	public void CancelCall(String number) {
		driver.makeGsmCall(number, GsmCallActions.CANCEL);
	}

	public void AcceptCall(String number) {
		driver.makeGsmCall(number, GsmCallActions.ACCEPT);
	}

	public void HoldCall(String number) {
		driver.makeGsmCall(number, GsmCallActions.HOLD);
	}


	public void installApp(String appPackage,String path) {
		if(!driver.isAppInstalled(appPackage)) {
			driver.installApp(path);
			System.out.println("App is installed successfully");
		}
		else {
			System.out.println("App is already installed");
		}
	}

	public void switchBetweenApps(String appPackage,String appActivity) {
		driver.executeScript(
				"mobile: startActivity",
				ImmutableMap.of("intent", appPackage + "/" + appActivity)
				);
	}

	public void queryAppState(String appPackage) {
		System.out.println(driver.queryAppState(appPackage));
	}

	public void screenRecordstart() {
		driver.startRecordingScreen();
		System.out.println("Screen Recording Started with default options");
	}

	public  void screenRecordstop(String string) throws IOException {
		String record=driver.stopRecordingScreen();
		System.out.println("Recording Stopped....");
		byte[] encode=Base64.getDecoder().decode(record);
		FileUtils.writeByteArrayToFile(new File(System.getProperty("user.dir")+"/test-output/screenRecordings/"+string+".mp4"), encode);
	}

	public  void screenRecordstartwithOptions() {
		driver.startRecordingScreen(new AndroidStartScreenRecordingOptions().withTimeLimit(Duration.ofSeconds(1800)).withBitRate(10000000).withVideoSize("1280x720"));
		System.out.println("Screen Recording Started with default options");
	}

	public void SendSms(String number) throws InterruptedException {
		Thread.sleep(2000);
		driver.sendSMS(number, "Hi John How are you I am chandu here!......");
	}

	public void DeviceRotation(int x, int y, int z) {
		// x,y,z will accepts only 0,90,180,270
		driver.rotate(new DeviceRotation(x, y, z));
	}

	public  void takeScreenshots(String fileName) throws IOException {
		File srcFile=driver.getScreenshotAs(OutputType.FILE);
		File targetFile=new File(System.getProperty("user.dir")+"/test-output/FailedScreenshots/"+fileName+".png");
		FileUtils.copyFile(srcFile, targetFile);
	}

	public void screenorientationPortrait() {
		driver.rotate(ScreenOrientation.PORTRAIT);
	}

	public void screenorientationLandscape() {
		driver.rotate(ScreenOrientation.LANDSCAPE);
	}

	public void getDeviceDateTime() {
		String time = driver.getDeviceTime();
		System.out.println(time);
		//Customized Date and Time
		System.out.println(driver.getDeviceTime("YYYY"));
		System.out.println(driver.getDeviceTime("MM"));
		System.out.println(driver.getDeviceTime("DD"));
		System.out.println(driver.getDeviceTime("HH"));
		System.out.println(driver.getDeviceTime("ss"));
	}

	public void getDisplayDensity() {
		Long displaydensity = driver.getDisplayDensity();
		System.out.println(displaydensity);
	}

	public void turnOnOffEmulator(String state) {
		String state1 = state.toLowerCase();
		driver.executeScript("mobile : powerAc", ImmutableMap.of(
				"state",state1));
		// or use
		//driver.setPowerAC(PowerACState.ON);
	}

	public void changeBatteryPower(String powerPercent){
		driver.executeScript("mobile : powerCapacity", ImmutableMap.of(
				"percent",powerPercent));
	}

	public void getRemoteAddress() {
		System.out.println(driver.getRemoteAddress());
	}

	public void EnableDisableData(String Status) {
		driver.toggleData();
		System.out.println("Device Data is : "+Status);
	}

	public void EnableDisableLocation(String Status) {
		driver.toggleLocationServices();
		System.out.println("Device Location is : "+Status);
	}

	public void EnableDisableWify(String Status) {
		driver.toggleWifi();
		System.out.println("Device Wifi is : "+Status);
	}

	public void Systembars() throws InterruptedException {
		Map<String, Map<String, Object>> info = driver.getSystemBars();
		System.out.println("Navigation Bars and Status Bar : "+info);
		Map<String, Object> map = ( Map<String, Object>)info.get("statusBar");
		Map<String, Object> map1 = ( Map<String, Object>)info.get("navigationBar");
		System.out.println("Status Bar is visible/not : "+ map.get("visible"));
		System.out.println("Status Bar height : "+ map.get("height"));
		System.out.println("Navigation Bar is visible/not : "+ map1.get("visible"));
		System.out.println("Navigation Bar height : "+ map1.get("height"));
	}

	public static void PushFileType1(String name) throws InterruptedException, IOException {
		//Push file from remote to local
		driver.pushFile("/sdcard/Pictures", new File(System.getProperty("user.dir")+"/src/test/resources/Storage/"+name));
		System.out.println("Pushed File Successfully");
	}

	public void pullFileType1() throws IOException {
		//pullFile
		byte[] pullFile1 = driver.pullFile("/sdcard/download/pushedSample.png");
		Files.write(Paths.get("pulledFile.png"), pullFile1);
		System.out.println("Pulled File Successfully");
	}

	public void PushFileType2() throws InterruptedException, IOException {
		//Push file from remote to local byte format
		File file = new File(System.getProperty("user.dir")+"/202.png");
		byte[] fileContent = Files.readAllBytes(file.toPath());
		byte[] base64String = Base64.getEncoder().encode(fileContent);
		driver.pushFile("/sdcard/download/myImage.png", base64String);
	}
	public void PullFolder() throws InterruptedException, IOException {
		byte[] folder = driver.pullFolder("/sdcard/download/dmsc.zip");
		Files.write(Paths.get("pulledFoleder.zip"), folder);
		System.out.println("Pulled Folder Successfully.....");
	}
	
	public static String getTimeStamp() {
	return	LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
	}
	
	
	public void selectDateFromCalandar(double x1,double y1,double x2,double y2) throws InterruptedException {
		// Get screen size
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		Thread.sleep(1000);
		
		// Calculate touch positions
		int startX = (int) (size.getWidth() * x1);
		int startY = (int) (size.getHeight() * y1); 	
		System.out.println(startX + "   " + startY);

		int endX = startX;
		int endY = (int) (size.getHeight() * y2);
		System.out.println(endX + "   " + endY);
		Thread.sleep(1000);
		// Pointer Input Class to create a sequence of actions
		PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");

		// Sequence of actions
		Sequence sequence = new Sequence(finger1, 1);
		sequence.addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
		        .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
		        .addAction(new Pause(finger1, Duration.ofMillis(10)))
		        .addAction(finger1.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), endX, endY))
		        .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		// Perform the sequence
		driver.perform(Collections.singletonList(sequence));
			Thread.sleep(1000);
	}
	
	public void ScrollBasedonXandYCoordinates(double x1,double y1,double x2,double y2) throws InterruptedException {
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		Thread.sleep(1000);
		// Calculate touch positions
		int startX = (int) (size.getWidth() * x1);
		int startY = (int) (size.getHeight() * y1); 	
		System.out.println(startX + "   " + startY);

		int endX = (int) (size.getWidth() * x2);
		int endY = (int) (size.getHeight() * y2);
		System.out.println(endX + "   " + endY);
		Thread.sleep(1000);
		// Pointer Input Class to create a sequence of actions
		PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");

		// Sequence of actions
		Sequence sequence = new Sequence(finger1, 1);
		sequence.addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
		        .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
		        .addAction(new Pause(finger1, Duration.ofMillis(10)))
		        .addAction(finger1.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), endX, endY))
		        .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		// Perform the sequence
		driver.perform(Collections.singletonList(sequence));
			Thread.sleep(1000);
	}
	
	public static void ScrollByElement(WebElement element) {
	      wait.until(ExpectedConditions.visibilityOf(element));
	       int SpeedValue=(int)(5000*2.625);
	       ((JavascriptExecutor)driver).executeScript("mobile: scrollGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
	    	"direction","down",
	    	"percent",1.0,
	    	"speed",SpeedValue
	    		   ));
	}
	
	
	public static void TerminatingApp() {
		terminateApp(appPackage);
	}
	
	
	public void VerifyingSuccessMessage(String ExpMEssage) {
		wait.until(ExpectedConditions.presenceOfElementLocated(Popup_success_Message_Test));
		String actMsg = driver.findElement(Popup_success_Message_Test).getText();
		System.out.println("Request Success Message is --> " + actMsg);
		Assert.assertEquals(ExpMEssage, actMsg);
	}
	
	public void VerifyingMessage(String ExpMEssage) {
		wait.until(ExpectedConditions.presenceOfElementLocated(PopupMessageTest));
		String actMsg = driver.findElement(PopupMessageTest).getText();
		System.out.println("Request unsuccess Message is --> " + actMsg);
		Assert.assertEquals(ExpMEssage, actMsg);
	}
	
	public void get_Popup_OK_Button() {
		driver.findElement(Popup_OK_Button).click();
	}

	public static void ResetApp() {
			Map<String, Object> args = new HashMap<>();
			args.put("command", "pm");
			args.put("args", List.of("clear", "com.ngteco.ngtecooffice"));
			driver.executeScript("mobile: shell", args);
	}
	
	
	
	
	public void validateNavigation(WebDriverWait wait, WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		assertTrue(element.isDisplayed());
//		assertFalse(!element.isDisplayed());
	}
	
	
	public void enterDataIntoFields(WebElement textField, String value) {
		  if (value != null && !value.isEmpty()) {
		        textField.sendKeys(value);
		    } else {
		        System.out.println("Data to send is null or empty.");
		    }
		}
	
	public void performClickAction(WebElement button) {
		button.click();
	}

	//Check box--------------------------------------------------------------------------------------
	public void selectCheckbox(WebElement checkbox) {
		boolean isChecked = checkbox.equals("true");

		if (!isChecked) {
			checkbox.click();
		}
	}
	//Scroll------------------------------------------------------------------------------------------------
	public void scrollToFindElement(AppiumDriver driver, WebElement element, String direction) {
		boolean flag = true;
		while (flag) {
			((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of("left", 100, "top",
					100, "width", 100, "height", 1500, "direction", direction, "percent", 0.5));
			if(element.isDisplayed()) {
				flag = false;
			}
		}
	}
	

}





















