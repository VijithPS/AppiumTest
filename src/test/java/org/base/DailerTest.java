package org.base;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;


public class DailerTest {
		private AndroidDriver driver;
		WebDriverWait wait;
		@SuppressWarnings("deprecation")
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
			driver = new AndroidDriver(url,caps);
			}
		
		@SuppressWarnings("deprecation")
		public void chrome() throws InterruptedException {
			WebElement dailpad = driver.findElement(By.id("com.google.android.dialer:id/dialpad_fab"));
			dailpad.click();
			WebElement one = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"1\")"));
			//WebElement two = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"2\")"));
			//WebElement three = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"3\")"));
			WebElement four = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"4\")"));
			WebElement five = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"5\")"));
			//WebElement six = driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"6\")"));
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
			WebElement dail = driver.findElement(By.id("com.google.android.dialer:id/dialpad_voice_call_button"));
			dail.click();
			System.out.println("number dail is done");
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement endcall = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.google.android.dialer:id/incall_end_call")));
			endcall.click();
			System.out.println("call end is done");
			}
		public void driverquit() {
			driver.quit();
		}
		public static void main(String[]args) throws MalformedURLException, InterruptedException {
			DailerTest test = new DailerTest();
		    test.initialisation();
		    test.chrome();
		    test.driverquit();
	}
}
