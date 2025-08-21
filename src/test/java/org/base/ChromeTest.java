package org.base;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;


public class ChromeTest {
		private AndroidDriver driver;
		@SuppressWarnings("deprecation")
		public void initialisation() throws MalformedURLException {
			DesiredCapabilities caps = new DesiredCapabilities();
			caps.setCapability("platformName", "Android");
			caps.setCapability("deviceName", "emulator-5554");
			caps.setCapability("automationName", "UiAutomator2");
			caps.setCapability("appActivity", "com.google.android.apps.chrome.Main");
			caps.setCapability("appPackage", "com.android.chrome");
			caps.setCapability("noReset", true); 
	        caps.setCapability("appWaitActivity", "*");
			URL url = new URL("http://127.0.0.1:4723/wd/hub");
			driver = new AndroidDriver(url,caps);
			}
		
		public void chrome() throws InterruptedException {
			WebElement frstbox = driver.findElement(By.xpath("//android.widget.EditText[@resource-id=\"com.android.chrome:id/search_box_text\"]"));
			frstbox.click();
			WebElement searchbox = driver.findElement(By.xpath("//android.widget.EditText[@resource-id=\"com.android.chrome:id/url_bar\"]"));
			searchbox.sendKeys("spiderman images");
			driver.pressKey(new KeyEvent(AndroidKey.ENTER));
			Thread.sleep(5000);
			driver.findElement(AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))" +
			        ".scrollIntoView(new UiSelector().textContains(\"Spiderman pics\"));"
			    ));
			WebElement pinterest = driver.findElement(By.xpath("//android.view.View[@text=\"800 Best Spiderman pics ideas\"]"));
			String text = pinterest.getText();
			String actual = "800 Best Spiderman pics ideas";
			System.out.println(text);
			Assert.assertEquals(text, actual);
		}
		public void driverquit() {
			driver.quit();
		}
		public static void main(String[]agrs) throws MalformedURLException, InterruptedException {
			ChromeTest obj = new ChromeTest();
			obj.initialisation();
			obj.chrome();
			obj.driverquit();
		}

}
