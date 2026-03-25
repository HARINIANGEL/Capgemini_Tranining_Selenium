package HandlingdropDown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DeselectMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(2000);
		Select sel=new Select(driver.findElement(By.id("select-multiple-native")));
		sel.selectByVisibleText("Fjallraven - Foldsac...");
		sel.selectByVisibleText("MBJ Women's Solid Sh...");
		sel.selectByVisibleText("DANVOUY Womens T Shi...");
		sel.selectByVisibleText("Mens Casual Premium ...");
		Thread.sleep(2000);
		//deselece by Index
		sel.deselectByIndex(0);
		Thread.sleep(2000);
		//deselect by value
		sel.deselectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		Thread.sleep(2000);
		//deselect by visible text
		sel.deselectByVisibleText("MBJ Women's Solid Sh...");
		Thread.sleep(2000);
		//deselect by contains visible text
		sel.deSelectByContainsVisibleText("DANVOUY");
		Thread.sleep(2000);
		
		//selecting values again
		sel.selectByVisibleText("Fjallraven - Foldsac...");
		sel.selectByVisibleText("MBJ Women's Solid Sh...");
		sel.selectByVisibleText("DANVOUY Womens T Shi...");
		sel.selectByVisibleText("Mens Casual Premium ...");
		Thread.sleep(2000);
		//deslecting all the values at once
		sel.deselectAll();
	}

}
