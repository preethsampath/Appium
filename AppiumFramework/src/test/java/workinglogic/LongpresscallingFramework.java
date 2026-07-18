package workinglogic;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
public class LongpresscallingFramework
{
AndroidDriver driver;
public LongpresscallingFramework longpresscallingFramework=new LongpresscallingFramework(driver);
public LongpresscallingFramework(AndroidDriver driver)
{
	this.driver = driver;
	PageFactory.initElements(new AppiumFieldDecorator(driver), this);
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
public void logic() throws MalformedURLException
{
	DesiredCapabilities caps=new DesiredCapabilities();
    caps.setCapability("app","C:/Users/PREETH SAMPATH/Downloads/APKFiles/resources/ApiDemos-debug.apk");
	caps.setCapability("deviceName","Preethemulator");
	caps.setCapability("platformName","Android");
	caps.setCapability("automationName","UIAutomator2");
//	UiAutomator2Options options=new UiAutomator2Options(caps);
	driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),caps);
	longpresscallingFramework.preferenceMenu.click();
	longpresscallingFramework.dependenciesMenu.click();
	longpresscallingFramework.wifiRadioButton.click();
	longpresscallingFramework.wifiSettingsOkButton.click();
	longpresscallingFramework.wifiSettingsTextBox.sendKeys("Lion");
	longpresscallingFramework.wifiSettingsOkButton.click();
}
}