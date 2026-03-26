package Demo;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LearningExtentReports {
	@Test
	public void practice() {
		//Create a New test
		ExtentReports test=new ExtentReports();
		//Create  a reporter
		ExtentSparkReporter spark=new ExtentSparkReporter("./Reports/sample_report.html");
		test.attachReporter(spark);
		ExtentTest ref = test.createTest("Sample Test");
		//login
		ref.info("---test execution started---");
		ref.pass("--The test Script has passed");
		ref.fail("--The test step has failed--");
		//Write the report
		test.flush();
	}

}
