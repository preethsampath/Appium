package workinglogic;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class Appiumstart {
	AppiumDriverLocalService service;
	AndroidDriver driver;
	
@Test
public void AppiumTest() throws MalformedURLException
{
	/*
	 * service=new AppiumServiceBuilder().withAppiumJS(new
	 * File("/AppiumFramework/src/main/java/practice/AppiumFramework/main.js"))
	 * .withIPAddress("127.0.0.1") .usingPort(4723).build(); service.start();
	 */
	UiAutomator2Options options =new UiAutomator2Options();
    options.setDeviceName("Preethemulator");
    options.setPlatformName("Android");
    options.setApp("C:\\Users\\PREETH SAMPATH\\Downloads\\APKFiles\\resources\\ApiDemos-debug.apk");
    driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.findElement(AppiumBy.accessibilityId("Views")).click();
   // driver.findElement(AppiumBy.accessibilityId("3. Preference dependencies")).click();
    //driver.findElement(By.id("android:id/checkbox")).click(); 
    driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Tabs\"));"));
    driver.quit();
    //service.stop();
}
}
