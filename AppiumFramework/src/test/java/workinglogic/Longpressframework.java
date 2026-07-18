package workinglogic;
import java.io.IOException;
import java.net.URL;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
public class Longpressframework {
AppiumDriver driver;
public Longpressframework(AndroidDriver driver)
{
	 this.driver=driver;
	 PageFactory.initElements(new AppiumFieldDecorator(driver),this); 
}
 	@AndroidFindBy(accessibility="Preference")
	public WebElement preferenceMenu;
	@AndroidFindBy(accessibility="3. Preference dependencies")
	public WebElement dependenciesMenu;
	@AndroidFindBy(id="android:id/checkbox")
	public WebElement wifiRadioButton;
	@AndroidFindBy(xpath="(android.widget.RelativeLayout)[2]")
	public WebElement wifiSettingsMenu;
	@AndroidFindBy(id="android:id/edit")
	public WebElement wifiSettingsTextBox;
	@AndroidFindBy(id="android:id/button1")
	public WebElement wifiSettingsOkButton;
	@Test
	public void demo() throws IOException
	{
		UiAutomator2Options options=new UiAutomator2Options();
		options.setDeviceName("Preethemulator");
		options.setApp("C:\\Users\\PREETH SAMPATH\\Downloads\\APKFiles\\resources\\ApiDemos-debug.apk");
		options.setPlatformName("Android");
		options.setAutomationName("UIAutomator2");
		driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
		preferenceMenu.click();
		dependenciesMenu.click();
		wifiRadioButton.click();
		((JavascriptExecutor)driver).executeScript("mobile:longClickGesture",ImmutableMap.of
		("elementId",((RemoteWebElement)wifiSettingsMenu).getId(),"duration",4000
		));
		wifiSettingsTextBox.sendKeys("Wifi");
		wifiSettingsOkButton.click();
	}
}