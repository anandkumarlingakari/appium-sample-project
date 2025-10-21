package appium.basicpackage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumServerStart {
	
	public static AppiumDriver driver;
	
	@BeforeClass()
	public void appiumserverinstall() throws MalformedURLException {
		
	
	//Starting Appium server through our script
			AppiumServiceBuilder service = new AppiumServiceBuilder();
			service.withIPAddress("127.0.0.1");
			service.usingPort(4723);
			AppiumDriverLocalService localservice = io.appium.java_client.service.local.AppiumDriverLocalService
					.buildService(service);
			localservice.start();
			System.out.println("appium server is started");
			
			DesiredCapabilities cap=new DesiredCapabilities();
			cap.setCapability("appium:automationName", "UiAutomator2");
			cap.setCapability("platformName", "Android");
			cap.setCapability("appium:deviceName", "Emulator");
			cap.setCapability("appium:app", "C:\\Users\\anand.lingakari\\Downloads\\General-Store.apk");
		   // URL url =new URL("http://172.18.110.226:4723");
			 driver=new AndroidDriver(new URL("http://127.0.0.1:4723"), cap);
		  //  AndroidDriver driver = new AndroidDriver(url,cap);
		    cap.setCapability("autoGrantPermissions", true);

		    // driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				
}

}
