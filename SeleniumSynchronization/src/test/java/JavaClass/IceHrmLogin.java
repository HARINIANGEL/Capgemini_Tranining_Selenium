package JavaClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IceHrmLogin {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://icehrmpro.gamonoid.com/login.php");
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("admin");
		driver.findElement(By.xpath("//button[.='Log in ']")).click();
       //validate
		driver.navigate().to("https://icehrmpro.gamonoid.com/?g=admin&n=employees&m=admin_Employees");
		driver.findElement(By.xpath("//span[.='Filter Employees']")).click();
		driver.findElement(By.id("rc_select_5")).click();
		driver.findElement(By.cssSelector("[title='Engineering Department']")).click();
		driver.findElement(By.xpath("//span[.='Save']")).click();
		//validation
		driver.navigate().back();
		driver.navigate().forward();
		driver.findElement(By.xpath("//span[.='Filter Employees']")).click();
		
		driver.findElement(By.xpath("//input[@class='ant-select-selection-search-input'  and @aria-controls='rc_select_7_list']")).click();
		
		driver.findElement(By.xpath("//span[.='Project Manager' and@title='Project Manager']")).click();
		
	}

}
