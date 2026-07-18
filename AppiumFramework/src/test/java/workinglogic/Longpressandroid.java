package workinglogic;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import com.google.common.collect.ImmutableMap;

public class Longpressandroid {
	AndroidDriver driver;
	@Test
	public void longpress() throws MalformedURLException
	{
		UiAutomator2Options options=new UiAutomator2Options();
		options.setDeviceName("Preethemulator");
		options.setApp("C:\\Users\\PREETH SAMPATH\\Downloads\\APKFiles\\resources\\ApiDemos-debug.apk");
		driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		driver.findElement(AppiumBy.accessibilityId("3. Preference dependencies")).click();
		driver.findElement(By.id("android:id/checkbox")).click();
		WebElement ele=driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout[2]/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.ListView/android.widget.LinearLayout[2]/android.widget.RelativeLayout/android.widget.TextView"));
		((JavascriptExecutor) driver).executeScript("mobile:longClickGesture", ImmutableMap.of
		("elementId", ((RemoteWebElement) ele).getId(),"duration",3000));
	}
}