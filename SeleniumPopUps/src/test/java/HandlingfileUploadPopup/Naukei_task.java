package HandlingfileUploadPopup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Naukei_task {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.id("register_Layer")).click();
		driver.findElement(By.xpath("//p[.='  I have work experience (excluding internships)']")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("resumeUpload")).sendKeys("C:\\Users\\HARINI ANGEL A\\Downloads\\1-00bbf851-f767-4bfc-93cc-9658bd6c816f.pdf");
	}
}
