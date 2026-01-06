package org.winqa.mobile.pages.Android;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.winqa.mobile.utils.AndroidAction;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FillForm extends AndroidAction {

	
	AndroidDriver driver;
	public FillForm(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameTextfield;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioFemale")
	private WebElement femaleRadioBtn;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioMemale")
	private WebElement maleRadioBtn;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement letsShopRadioBtn;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/spinnerCountry")
	private WebElement countryDropdown;
	
	
	public void setName(String value) {
		nameTextfield.sendKeys(value);
		hideKeyboard();
		
	}
	
	public void selectGender(String value) {
		if(value.equalsIgnoreCase("Female")) {
			femaleRadioBtn.click();
		}
		else{
			maleRadioBtn.click();
		}
	}
	
	public void selectCountry(String value) {
		countryDropdown.click();
		scrollToTest(value);
		driver.findElement(By.xpath("//*[contains(@text,'"+value+"')]")).click();
	}
	
	public ProductCatalogue letsShop() {
		letsShopRadioBtn.click();
		return new ProductCatalogue(driver);
	}
	
	

}
