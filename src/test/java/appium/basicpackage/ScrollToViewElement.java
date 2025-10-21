package appium.basicpackage;

import org.testng.annotations.Test;

import appiumscriptstest.BaseClass_infor_page;
import appiumscriptstest.FirstAppiumscript;
import io.appium.java_client.AppiumBy;

public class ScrollToViewElement extends FirstAppiumscript{

	

	@Test
	public void scrollTestElement() {

		driver.findElement(AppiumBy.accessibilityId("Views")).click();

		driver.findElement(
				AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));

		driver.findElement(AppiumBy.accessibilityId("WebView")).click();

	}

}
