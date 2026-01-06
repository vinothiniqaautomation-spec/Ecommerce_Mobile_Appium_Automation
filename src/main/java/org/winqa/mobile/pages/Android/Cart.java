package org.winqa.mobile.pages.Android;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.winqa.mobile.utils.AndroidAction;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Cart extends AndroidAction {
	AndroidDriver driver;
	public Cart(AndroidDriver driver) {
		super(driver);
		this.driver= driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productPrice")
	private List<WebElement> productPriceList;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement totalAmountLabel;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
	private WebElement termsButton;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/alertTitle")
	private WebElement termsAlertTitle;
	
	@AndroidFindBy(id="android:id/button1")
	private WebElement closeButton;
	
	@AndroidFindBy(xpath="(//android.widget.CheckBox)[1]")
	private WebElement conditonCheckbox;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
	private WebElement proceedCheckoutBtn;
	
	@FindBy(name="q")
	private WebElement googleSearchField;
	
	@FindBy(xpath="//*[@type='submit']")
	private WebElement googleSearchBtn;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/toolbar_title")
	private WebElement toolbarTitle;
	
	public void performPriceValidation() throws InterruptedException {
		Thread.sleep(3000);
		waitElementToAppear(toolbarTitle, "Cart",driver);
		int totalCartProducts = productPriceList.size();
		 double sum=0;
		for(int i=0; i<totalCartProducts; i++) {
			
			String price =productPriceList.get(i).getText();
			double formattedPrice = Double.parseDouble(price.substring(1));
			sum =sum+formattedPrice;
			
		}
		
		String totalPrice =totalAmountLabel.getText();
		String formattedTotalPrice=totalPrice.substring(1);
		double doubleFOrmattedPrice=Double.parseDouble(formattedTotalPrice);
		
		Assert.assertEquals(doubleFOrmattedPrice, sum);
	}
	

	public void clickTermsButton() {
		longPress(termsButton);
	}
	
	public void performTermsvalidation() throws InterruptedException {
		String termsTitle=termsAlertTitle.getText();
		Assert.assertEquals(termsTitle, "Terms Of Conditions");
		closeButton.click();
		conditonCheckbox.click();
		proceedCheckoutBtn.click();
		Thread.sleep(6000);
	}
	
	public void performbrowservalidation() throws InterruptedException {
	
			switchContext("WEBVIEW_com.androidsample.generalstore");
			googleSearchField.sendKeys("rahul shetty academy");
		//	googleSearchField.submit();
			Thread.sleep(5000);
			performEnterOnAndroid();
			performBackOnAndroid();
			switchContext("NATIVE_APP");
			
			
	}
	

}
