package WebelementIntegrationMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		WebElement searchbtn = driver.findElement(By.id("nav-search-submit-button"));
		Dimension dims = searchbtn.getSize();
		System.out.println("The Dimension of the Search button is:"+dims);
		dims.getHeight();
		System.out.println(dims.height);
		dims.getWidth();
		System.out.println(dims.width);
		System.out.println(searchbtn.getCssValue("height"));

	}

}
