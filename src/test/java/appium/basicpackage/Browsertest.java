package appium.basicpackage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class Browsertest {
	
	
	@Test()	
	public void browserusingtest() throws MalformedURLException {

	DesiredCapabilities cap=new DesiredCapabilities();
	cap.setCapability("appium:automationName", "UiAutomator2");
	cap.setCapability("platformName", "Android");
	cap.setCapability("appium:deviceName", "Emulator");
	cap.setCapability("appium:chromedriverAutodownload", true);

	URL url = new URL("http://127.0.0.1:4723");
	AndroidDriver driver = new AndroidDriver(url, cap);

	driver.get("https://www.google.com");
	System.out.println("✅ Browser launched successfully!");
	
	driver.findElement(By.cssSelector("input[name='q']")).click();
	driver.findElement(By.cssSelector("input[name='q']")).sendKeys("Anand");

    
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
}
}
