package org.winqa.mobile.testutils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReporterNG {
	 static ExtentReports reports;
	public static ExtentReports getReporterObject() {
		File file= new File(System.getProperty("user.dir")+ "//reports//index.html");
		ExtentSparkReporter reporter = new ExtentSparkReporter(file);
		reporter.config().setReportName("Mobile Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		 reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Tester", "Vinothini Anandharajan");
		return reports;
	}

}
