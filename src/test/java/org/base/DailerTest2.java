package org.base;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;

// Extent Reports imports
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class DailerTest2 {
	
	private AndroidDriver driver;
	WebDriverWait wait;

	// Extent Reports variables
	ExtentReports extent;
	ExtentTest test;

	@BeforeSuite
	public void setupReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter("DialerTestReport.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);
		extent.setSystemInfo("Tester", "Vijith");
		extent.setSystemInfo("Environment", "QA");
	}

	@SuppressWarnings("deprecation")
	@BeforeClass
	public void initialisation() throws MalformedURLException {
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("platformName", "Android");
		caps.setCapability("deviceName", "emulator-5554");
		caps.setCapability("automationName", "UiAutomator2");
		caps.setCapability("appActivity", "com.google.android.dialer.extensions.GoogleDialtactsActivity");
		caps.setCapability("appPackage", "com.google.android.dialer");
		caps.setCapability("noReset", true); 
		caps.setCapability("appWaitActivity", "*");
		URL url = new URL("http://127.0.0.1:4723/wd/hub");
		driver = new AndroidDriver(url, caps);
	}

	@SuppressWarnings("deprecation")
	@Test
	public void chrome() throws InterruptedException {
		test = extent.createTest("Dialer Test - Make and End Call");

		test.info("Opening dial pad");
		WebElement dailpad = driver.findElement(By.id("com.google.android.dialer:id/dialpad_fab"));
		dailpad.click();

		test.info("Dialing number");
		WebElement one = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"1\")"));
		WebElement four = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"4\")"));
		WebElement five = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"5\")"));
		WebElement seven = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"7\")"));
		WebElement eight = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"8\")"));
		WebElement nine = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"9\")"));
		WebElement zero = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"0\")"));

		eight.click();
		seven.click();
		five.click();
		four.click();
		nine.click();
		one.click();
		zero.click();
		one.click();
		nine.click();
		eight.click();

		test.info("Placing the call");
		WebElement dail = driver.findElement(By.id("com.google.android.dialer:id/dialpad_voice_call_button"));
		dail.click();
		System.out.println("number dial is done");
		test.pass("Number dialed successfully");

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement endcall = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.google.android.dialer:id/incall_end_call")));
		endcall.click();
		System.out.println("call end is done");
		test.pass("Call ended successfully");
	}

	@AfterMethod
	public void getResult(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			test.fail("Test Failed: " + result.getThrowable());
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test Passed");
		}
	}

	@AfterClass
	public void driverquit() {
		driver.quit();
		extent.flush(); // Write report to file
	}
}