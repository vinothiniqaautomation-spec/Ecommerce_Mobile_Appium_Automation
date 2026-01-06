package org.winqa.mobile.testutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.winqa.mobile.utils.AppiumUtils;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest extends AppiumUtils{


	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	private static final String APP_PKG = "com.androidsample.generalstore";
	@BeforeClass(alwaysRun = true)
	public void configureAppium() throws URISyntaxException, IOException {
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//org/winqa//mobile//resources//config.properties");
		prop.load(fis);
		
		String ipAddress =prop.getProperty("ipAddress");
		String port =prop.getProperty("port");
		int portNumber= Integer.parseInt(port);
		String androidDeviceName =prop.getProperty("AndroidDeviceName");
		
		System.out.println(androidDeviceName);
		 service = startAppiumServer(ipAddress,portNumber);
		// service = new AppiumServiceBuilder().withAppiumJS(new File("C://Users//Vinothini//AppData//Roaming//npm//node_modules//appium//build//lib//main.js")).withIPAddress("127.0.0.1").usingPort(4723).build();
			//service.start();
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(androidDeviceName);
		options.setApp(System.getProperty("user.dir")+"//src//main//java//org//winqa//mobile//resources//General-Store.apk");
	//	options.setAppPackage("io.appium.android.apis");
		//options.setAppPackage("com.androidsample.generalstore");
		//options.setAppActivity("com.androidsample.generalstore.MainActivity");
		//options.setAppActivity(".ApiDemos");
	
		options.setChromedriverExecutable("C://Users//Vinothini//AustraliaProject//Eclipse//chromedriver.exe");
		//options.setUdid("emulator-5554");
		options.setAutomationName("UiAutomator2");

		options.setCapability("uiautomator2ServerLaunchTimeout", 120000);
		options.setCapability("adbExecTimeout", 120000);

		// driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		 driver = new AndroidDriver(service.getUrl(), options);
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	public void closeAndOpenApp() throws InterruptedException {
	
		 driver.terminateApp(APP_PKG);   // close
	    driver.activateApp(APP_PKG);
	    Thread.sleep(5000);
//		    driver.resetApp();
//		 //   driver.
		
		//((JavascriptExecutor)driver).executeScript("mobile: startActivity", ImmutableMap.of("intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));
	}

	@AfterClass(alwaysRun = true)
	public void teardown() {
		driver.quit();
		service.stop();
	}
}
