package org.winqa.mobile.test;
import java.time.Duration;
	import java.util.Set;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.winqa.mobile.testutils.BaseTest;

import io.appium.java_client.AppiumBy;

	
	public class Ecommerce_HomePage extends BaseTest {
		
		
		@BeforeMethod(alwaysRun = true)
		public void presetup() throws InterruptedException {
			closeAndOpenApp();
		}
		
		@Test()
		public void FillFormErrorMessage() throws InterruptedException {
			
			driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
			driver.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
			driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Australia\"))"));
		driver.findElement(By.xpath("//*[contains(@text,'Australia')]")).click();
			driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		String toastMessage=driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("name");
		Assert.assertEquals(toastMessage, "Please enter  name");
			
		
	}
		@Test
		public void FillFormHappyFlow() throws InterruptedException {
			
		
			
			driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("WINOPINKIECUTIE");
			driver.hideKeyboard();
			driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
			driver.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
			driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Australia\"))"));
			driver.findElement(By.xpath("//*[contains(@text,'Australia')]")).click();
			driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
			Assert.assertTrue(driver.findElements(By.xpath("(//android.widget.Toast)[1]")).size()<1);
	
			
		
	}
}
