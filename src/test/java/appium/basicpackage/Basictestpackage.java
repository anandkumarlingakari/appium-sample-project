package appium.basicpackage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class Basictestpackage {
	
	@Test
	public void basictest() throws MalformedURLException, InterruptedException {
	
	DesiredCapabilities cap=new DesiredCapabilities();
	cap.setCapability("appium:automationName", "UiAutomator2");
	cap.setCapability("platformName", "Android");
	cap.setCapability("appium:deviceName", "Emulator");
	cap.setCapability("appium:app", "C:\\Users\\anand.lingakari\\Downloads\\General-Store.apk");
   // URL url =new URL("http://172.18.110.226:4723");
	AndroidDriver driver=new AndroidDriver(new URL("http://127.0.0.1:4723"), cap);
  //  AndroidDriver driver = new AndroidDriver(url,cap);
    cap.setCapability("autoGrantPermissions", true);

    // driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
     driver.findElement(By.id("android:id/text1")).isDisplayed();
     
     driver.findElement(By.id("android:id/text1")).click();
		WebElement Denmark = driver.findElement(
				AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Denmark\"));"));

		Denmark.click();

		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Anand");

		driver.findElement(By.id("com.androidsample.generalstore:id/radioMale")).click();

		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		driver.findElement(AppiumBy
				.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Jordan 6 Rings\"));"));

		driver.findElements(By
				.xpath("//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"]"))
				.get(0).click();

		driver.findElements(By
				.xpath("//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"]"))
				.get(1).click();

		driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();

		driver.findElement(By.className("android.widget.CheckBox")).click();

		driver.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();

		Thread.sleep(7000);
		driver.quit();
   
	}
}