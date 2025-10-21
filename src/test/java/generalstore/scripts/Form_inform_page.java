package generalstore.scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import appiumscriptstest.Actions_infor_page;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Form_inform_page extends Actions_infor_page{
	
	AppiumDriver driver;
	
	public Form_inform_page(AppiumDriver driver) {
		super(driver);
		this.driver = driver;
		
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	//AndroidDriver driver;


	@AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
	private WebElement name;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/radioFemale")
	private WebElement femaleOption;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/radioMale")
	private WebElement maleOption;

	@AndroidFindBy(id = "android:id/text1")
	private WebElement dropdown;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
	private WebElement shopbutton;

	public void setName(String uname) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(name));
		Thread.sleep(3000);
		name.sendKeys(uname);
	}

	public void setGender(String gender) {
		if (gender.contains("female"))
			femaleOption.click();
		else
			maleOption.click();
	}

	public void setCountrySelection(String countryname) {
		dropdown.click();
		scrollToText(countryname);
		driver.findElement(By.xpath("//android.widget.TextView[@text='" + countryname + "']")).click();
	}

	public Product_inform_page submitform() {
		shopbutton.click();
		return new Product_inform_page(driver);
	}


}
