package relativelocator;

import java.awt.Dimension;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningManage {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		 Options ref=driver.manage();
		 Window w=ref.window();
		 w.maximize();
		 
		 driver.manage().window().maximize();
		 //optimized solution
		 driver.manage().window().getSize();
		 
		 //setting the sixe of the browser
		 Dimension dim=new Dimension(1500,500);
		 System.out.println(driver.manage().window().getSize());
		 Thread.sleep(2000);
		 driver.quit();

	}

}
