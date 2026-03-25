package Practice;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class OrangeHrmValidateUsingSoftAssert {
	@Test
	public void logIn() {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[.=' Login ']")).click();
		//validation
		String actualValue=driver.findElement(By.xpath("//h6[.='Dashboard']")).getText();
		String expectedValue="Dashboard";
		SoftAssert sa=new SoftAssert();
		
		if(expectedValue.equals(actualValue)) {
			System.out.println("verified");
		}else {
			System.out.println("failed");
		}
		
}
}
