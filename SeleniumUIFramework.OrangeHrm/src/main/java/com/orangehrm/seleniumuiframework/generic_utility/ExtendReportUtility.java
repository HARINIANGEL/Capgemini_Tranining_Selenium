package com.orangehrm.seleniumuiframework.generic_utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReportUtility {
	public static ExtentReports extent;
	
	public static ExtentReports  getExtentInstance() {
		if(extent==null) {
			ExtentSparkReporter spark=new ExtentSparkReporter("./Reports/test_result.html");
			//ReporterConfiguration
			spark.config().setReportName("OrangeHRM UI Automation Report");
			spark.config().setDocumentTitle("Test Results");
			extent=new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("Automation Tester","Angel ");
			extent.setSystemInfo("UI_Automation_Framework","Selenium+TestNG");
		}
		return extent;
	}

}
