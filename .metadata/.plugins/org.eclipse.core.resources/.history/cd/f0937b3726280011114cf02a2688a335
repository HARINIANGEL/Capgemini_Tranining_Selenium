package Demo;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.orangehrm.seleniumuiframework.generic_utility.ScreenShotUtility;
import com.orangehrm.seleniumuiframework.generic_utility.WebDriverUtility;
import com.orangehrm.seleniumuiframework.object_repository.DashBoardPage;
import com.orangehrm.seleniumuiframework.object_repository.LoginPage;

public class CaptureScreeShot {
	@Test(invocationCount = 2)
	public void screenShot() throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		WebDriverUtility wu=new WebDriverUtility(driver);
		LoginPage lp=new LoginPage(driver);
		DashBoardPage dsp=new DashBoardPage(driver);
		ScreenShotUtility su=new ScreenShotUtility();
		
		//Creating a method for time-stamp
		String timestamp = new SimpleDateFormat("yyyy-mm-dd[hh-mm-ss]").format(new Date());
		
		
		wu.configMaximizedBrowser();
		wu.waitForElementsToLoad(20);
		wu.navigateToApplication("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		lp.login("Admin", "admin123");
		Thread.sleep(3000);
		
		//Capture the ScreenShot of page
		su.captureScreenShot(driver,"DashboardPage");
		
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File temp=ts.getScreenshotAs(OutputType.FILE);
//		File perm=new File("./Reports/DashBoard"+timestamp+".png");
//		FileHandler.copy(temp, perm);
//		
		//capture the screenshot of webElement
		
		su.captureScreenShot(dsp.getRecruitmentLink(), "recruitement");
//		WebElement recruitementLink=dsp.getRecruitmentLink();
//		File tempsrc=recruitementLink.getScreenshotAs(OutputType.FILE);
//		File permTrg=new File("./Reports/recrutimentlink"+timestamp+".png");
//		FileHandler.copy(tempsrc, permTrg);
	}

}
