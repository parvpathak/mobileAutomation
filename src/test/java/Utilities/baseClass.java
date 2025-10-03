package Utilities;

import java.io.*;
import java.util.Arrays;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

public class baseClass {

	private DesiredCapabilities cap;
	private URL url;
	private AppiumDriverLocalService service;
	private AppiumServiceBuilder builder;
	protected static AndroidDriver driver;

	public AndroidDriver initializeDrivers(String platform,String platformVersion,String device,String appPath)
			throws IOException {
		// reset capabilities for fresh start
		cap = new DesiredCapabilities();
		cap.setCapability("appium:platformName", platform);
		cap.setCapability("appium:platformVersion", platformVersion);
		cap.setCapability("appium:deviceName", device);
		cap.setCapability("appium:app", appPath);
		cap.setCapability("appium:automationName", "UiAutomator2");
		cap.setCapability("appium:noReset", false); // ensure fresh app state
		cap.setCapability("appium:fullReset", true); // clear app data
		cap.setCapability("appium:newCommandTimeout", 600);
		cap.setCapability("uiautomator2ServerLaunchTimeout", 120000);

		// Wait for service to start before creating driver
		if (service == null || !service.isRunning()) {
			startService();
		}

		url = service.getUrl();
		driver = new AndroidDriver(url, cap);

		// Set implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		return driver;
	}

	public void startService() throws IOException {

		if (service != null && service.isRunning()) {
			service.stop();
			System.out.println("Previous Appium Service Stopped");
		}

		builder = new AppiumServiceBuilder()
				.usingDriverExecutable(new File("C:\\Program Files\\nodejs\\node.exe"))
				.withAppiumJS(new File("C:\\Users\\parvpathak\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1")
				.usingAnyFreePort() // prevents EADDRINUSE error
				.withArgument(GeneralServerFlag.BASEPATH, "/wd/hub")
				.withArgument(GeneralServerFlag.LOG_LEVEL, "info") // changed from "error" to "info" for full logs
				.withArgument(GeneralServerFlag.LOG_TIMESTAMP)
				.withTimeout(Duration.ofSeconds(60));

		service = AppiumDriverLocalService.buildService(builder);
		service.clearOutPutStreams(); // clears previous
		service.addOutPutStream(System.out);


		try {
			service.start();
			if (service.isRunning()) {
				System.out.println("Appium Service Started Successfully"+ service.getUrl());
			} else {
				throw new RuntimeException("Appium Service failed to start!");
			}
		} catch (Exception e) {
			System.err.println("Error starting Appium Service: " + e.getMessage());
			throw e;
		}
	}

	public void stopService() {
		try {
			if (driver != null) {
				driver.quit();
				driver = null;
			}
			if (service != null && service.isRunning()) {
				service.stop();
				System.out.println("Appium Service Stopped Successfully");
			}
		} catch (Exception e) {
			System.out.println("Error stopping service: " + e.getMessage());
		}
	}
}
