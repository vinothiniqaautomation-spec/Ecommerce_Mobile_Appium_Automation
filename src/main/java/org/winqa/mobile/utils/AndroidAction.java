package org.winqa.mobile.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class AndroidAction extends AppiumUtils {
	
	AndroidDriver driver;
	
	public AndroidAction(AndroidDriver driver) {
	
		this.driver = driver;
	}
	
	public void longPress(WebElement ele) {
		((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", 
				ImmutableMap.of("elementId",((RemoteWebElement)ele).getId()));
	}
	
	public void scrollToAction() {
		boolean canScrollMore;
		do {
		canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
			    "left", 100, "top", 100, "width", 200, "height", 200,
			    "direction", "down",
			    "percent", 1.0
			));
		}while(canScrollMore);
	}
	
	public void scrollToTest(String value) {
	driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+value+"\"))"));
	}
	
	public void hideKeyboard() {
		driver.hideKeyboard();
	}
	
	public void switchContext(String value) {
		driver.context(value);
	}
	
	public void performEnterOnAndroid() {
		driver.pressKey(new KeyEvent(AndroidKey.ENTER));
		
	}
	public void performBackOnAndroid() {
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
	}
	
	public void swipeIntoAction(WebElement ele) {
		((JavascriptExecutor)driver).executeScript("mobile: swipeGesture", ImmutableMap.of("elementId",
				((RemoteWebElement)ele).getId(), "direction","left",
				"percent", 0.75));
	}

}
