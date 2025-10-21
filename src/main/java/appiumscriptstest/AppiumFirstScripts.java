package appiumscriptstest;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AppiumFirstScripts {

	public static <Webelement> void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub
		DesiredCapabilities cap=new DesiredCapabilities();
		cap.setCapability("appium:automationName", "UiAutomator2");
		cap.setCapability("platformName", "Android");
		cap.setCapability("appium:platformVersion", "16");
		cap.setCapability("appium:deviceName", "Emulator");
		cap.setCapability("appium:app", "C:\\Users\\anand.lingakari\\Downloads\\ApiDemos.apk");
        URL url =new URL("http://172.18.110.226:4723/");
        AndroidDriver driver = new AndroidDriver(url,cap);
        WebElement myElement = driver.findElement(AppiumBy.xpath("//*[@text=\"Accessibility\"]"));
        System.out.println(myElement.getText());
        myElement.click();
	}

}
