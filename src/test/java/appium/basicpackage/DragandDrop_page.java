package appium.basicpackage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import appiumscriptstest.BaseClass_infor_page;
import appiumscriptstest.FirstAppiumscript;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class DragandDrop_page extends FirstAppiumscript{
	

	@Test
	public void DragandDropmethods() throws MalformedURLException, InterruptedException
	{
		
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	     
	     driver.findElement(AppiumBy.accessibilityId("Views")).click();
			
			driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
			
			WebElement src=driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
			
			((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
				    "elementId", ((RemoteWebElement) src).getId(),
				    "endX", 616,
				    "endY", 556
				));
	}

}
