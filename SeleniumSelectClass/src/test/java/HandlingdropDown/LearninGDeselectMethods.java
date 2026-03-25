package HandlingdropDown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearninGDeselectMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(3000);
		
		Select sel=new Select(driver.findElement(By.id("select-multiple-native")));
		sel.selectByVisibleText("John Hardy Women's L...");
		sel.selectByVisibleText("Solid Gold Petite Mi...");
		sel.selectByVisibleText("White Gold Plated Pr...");
	    sel.selectByVisibleText("Pierced Owl Rose Gol...");
		Thread.sleep(3000);
	
		sel.deselectByIndex(5);
		Thread.sleep(2000);
		sel.deselectByValue("Pierced Owl Rose Gold Plated Stainless Steel Double");
		Thread.sleep(2000);
		sel.deSelectByContainsVisibleText("John Hardy Women's L...");
		Thread.sleep(2000);
		sel.deselectByVisibleText("White Gold Plated Pr...");
		
		Thread.sleep(2000);
        sel.selectByVisibleText("John Hardy Women's L...");
		sel.selectByVisibleText("Solid Gold Petite Mi...");
		sel.selectByVisibleText("White Gold Plated Pr...");
        sel.selectByVisibleText("Pierced Owl Rose Gol...");
        
		Thread.sleep(3000);
		sel.deselectAll();
	
		
	
	
	}

}
