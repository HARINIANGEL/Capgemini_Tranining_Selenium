package HandlingPopUps;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		Thread.sleep(3000);
		//clicking on view more of laptops
		driver.findElement(By.xpath("//h2[.='Laptop']/..//button")).click();
		//Switching the tool control to child window to perform actions on its web element
		String parentId=driver.getWindowHandle();
		Set<String> allwindow=driver.getWindowHandles();
		allwindow.remove(parentId);
		for(String wb:allwindow) {
			driver.switchTo().window(wb);
		}
		//click add to cart in child window
		WebElement addToCart=driver.findElement(By.tagName("button"));
		addToCart.click();
		addToCart.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[name()='svg']")).click();
		Thread.sleep(2000);
		WebElement shoppingcart = driver.findElement(By.tagName("h2"));
		if(shoppingcart.isDisplayed()) {
			System.out.println("testcase:pass");
		}else {
			System.out.println("testcase:fail");
		}



	}

}
