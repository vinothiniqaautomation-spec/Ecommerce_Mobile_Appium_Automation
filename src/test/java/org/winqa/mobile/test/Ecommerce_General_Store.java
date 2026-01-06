package org.winqa.mobile.test;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.winqa.mobile.pages.Android.Cart;
import org.winqa.mobile.pages.Android.FillForm;
import org.winqa.mobile.pages.Android.ProductCatalogue;
import org.winqa.mobile.testutils.BaseTest;
import org.winqa.mobile.utils.*;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class Ecommerce_General_Store extends BaseTest {

	@BeforeMethod(alwaysRun = true)
	public void presetup() throws InterruptedException {
		closeAndOpenApp();
	}
	
	@Test(dataProvider = "getData", groups= {"Smoke"})
	public void productE2ESubmisson(HashMap<String, String> testdata) throws InterruptedException {
		
		FillForm form = new FillForm(driver);
		form.setName(testdata.get("name"));
		form.selectGender(testdata.get("gender"));
		form.selectCountry(testdata.get("country"));
		ProductCatalogue catalogue=form.letsShop();

		catalogue.selectProducts("Jordan 6 Rings");
		Cart cart=catalogue.clickCartImage();
	
		cart.performPriceValidation();
		cart.clickTermsButton();
		cart.performTermsvalidation();
		cart.performbrowservalidation();
	
}
	
	@DataProvider
	public Object[][] getData() throws IOException {
	List<HashMap<String, String>> data=	getJSONData(System.getProperty("user.dir")+"//src//main//java//org//winqa//mobile//testData//EcommerceStore.json");
		
	Object[][] result = new Object[data.size()][1];
	for(int i=0;i<data.size();i++) {
		result[i][0] = data.get(i);
	}
	
	return result;
		
	}
}
