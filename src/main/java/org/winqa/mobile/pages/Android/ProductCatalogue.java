package org.winqa.mobile.pages.Android;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.winqa.mobile.utils.AndroidAction;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductCatalogue extends AndroidAction {
	
	AndroidDriver driver;
	public ProductCatalogue(AndroidDriver driver) {
		super(driver);
		this.driver= driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productName")
	private List<WebElement> productNameList;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productAddCart")
	private List<WebElement> addToCart;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	private WebElement cartImage;
	
	
	public void selectProducts(String scrollvalue) {
		scrollToTest(scrollvalue);
		int totalproductCount=productNameList.size();
		for(int i=0; i<totalproductCount; i++) {
			
			String productName=productNameList.get(i).getText();
			System.out.println(productName);
			if(productName.contains("Jordan")){
				addToCart.get(i).click();
			
		}}
	}
	
	
	
	
	public Cart clickCartImage() {
		cartImage.click();
		return new Cart(driver);
	}
	
	

}
