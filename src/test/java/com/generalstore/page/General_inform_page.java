package com.generalstore.page;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import appiumscriptstest.BaseClass_infor_page;
import generalstore.scripts.Cart_Page_infor;
import generalstore.scripts.Form_inform_page;
import generalstore.scripts.Product_inform_page;

public class General_inform_page extends BaseClass_infor_page {

	@Test(dataProvider = "loginData")
	public void GeneralStoretest(HashMap<String, String> input) throws InterruptedException {
		// Fill out the form
		Form_inform_page fm = new Form_inform_page(driver);
		fm.setName(input.get("name"));
		fm.setGender(input.get("gender"));
		fm.setCountrySelection(input.get("country"));
		

		// Navigate to the Products page
		Product_inform_page pc = fm.submitform();

		// Add items to the cart
		pc.addItemtoCrtbyIndex(0);
		pc.addItemtoCrtbyIndex(0);

		// Navigate to the Cart page
		Cart_Page_infor cp = pc.goToCartPage();

		// Verify the total price
		double totalSum = cp.getProductsSum();
		double displayedSum = cp.getTotalAmountDisplayed();
		Assert.assertEquals(totalSum, displayedSum, "The calculated total does not match the displayed total.");

		// Accept terms and proceed
//		cp.acceptterms();
		cp.clickCheckBox();
		cp.clickProceed();
	}
	
	@DataProvider(name = "loginData")
    public Object[][] getData() throws IOException {
        String filePath = System.getProperty("user.dir") + "/src/test/java/TestData/data.json";
        List<HashMap<String,String>> data = getJsonData(filePath);

        Object[][] obj = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            obj[i][0] = data.get(i);
        }
        return obj;
    }
	
	/*@DataProvider(name = "loginData")
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonData(
				System.getProperty("user.dir") + "\\src\\test\\java\\TestData\\Data.json");
		return new Object[][] { { data.get(0) }, { data.get(1) }, { data.get(2) } };
*/

	/*@DataProvider(name = "loginData")
	public Object[][] getData() {
		HashMap<String, String> map1 = new HashMap<>();
		map1.put("name", "Anand");
		map1.put("gender", "male");
		map1.put("country", "Denmark");
		
		return new Object[][] { { map1 } , { map2 } };
	}*/
}

