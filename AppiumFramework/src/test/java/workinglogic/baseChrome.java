package workinglogic;


import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class baseChrome
{
public static  AndroidDriver capabilities() throws MalformedURLException
{
	AndroidDriver driver;
	DesiredCapabilities cap=new DesiredCapabilities();
	cap.setCapability(MobileCapabilityType.DEVICE_NAME, "Android Device");
	cap.setCapability(MobileCapabilityType.AUTOMATION_NAME, "uiautomator2");
	cap.setCapability(MobileCapabilityType.BROWSER_NAME, "Chrome");
	driver=new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"),cap); 
	return driver;
}
}
