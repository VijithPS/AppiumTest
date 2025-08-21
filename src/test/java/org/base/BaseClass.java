package org.base;




import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

@SuppressWarnings("deprecation")
public class BaseClass {

    private AndroidDriver driver;

    @BeforeClass
    public void setup() throws MalformedURLException {
    	DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("appPackage", "com.google.android.apps.messaging");
        caps.setCapability("appActivity", "com.google.android.apps.messaging.ui.ConversationListActivity");
        caps.setCapability("noReset", true); 
        caps.setCapability("appWaitActivity", "*");//984,2141
        URL url = new URL("http://127.0.0.1:4723/wd/hub");
        driver = new AndroidDriver(url, caps);
    }

	@Test
    public void sampleTest() throws InterruptedException {
        System.out.println("App launched successfully!");
        WebElement startChat = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Start chat']"));
        startChat.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement recipient = driver.findElement(By.xpath("//android.widget.MultiAutoCompleteTextView[@resource-id=\"com.google.android.apps.messaging:id/recipient_text_view\"]"));
        recipient.click();
        recipient.sendKeys("8754910198");
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
        //new TouchAction<>(driver).tap(PointOption.point(993, 2114)).perform();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement messageBox = driver.findElement(By.xpath("//android.widget.EditText[@resource-id=\"com.google.android.apps.messaging:id/compose_message_text\"]"));
        messageBox.sendKeys("hi vijay");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement sendButton = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Send SMS']"));
        sendButton.click();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
