package workinglogic;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DragandDropGesture {
	
AndroidDriver driver;
	
	@Test
	public void DragandDrop() throws MalformedURLException
	{
		UiAutomator2Options options=new UiAutomator2Options();
		options.setDeviceName("Preethemulator");
		options.setApp("C:\\Users\\PREETH SAMPATH\\Downloads\\APKFiles\\resources\\ApiDemos-debug.apk");
		driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
		WebElement source=driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
		((JavascriptExecutor) driver).executeScript("mobile:dragGesture",ImmutableMap.of
		("elementId", ((RemoteWebElement) source).getId(),
		"endX",619,
		"endY",560));
		String result=driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout[2]/android.widget.RelativeLayout/android.widget.TextView[2]")).getText();
		Assert.assertEquals("Dropped!",result );
}
}