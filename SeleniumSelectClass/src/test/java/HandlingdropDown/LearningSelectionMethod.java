package HandlingdropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearningSelectionMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		WebElement dropdown=driver.findElement(By.id("Skills"));
		//making object of select class
		Select sel=new Select(dropdown);
		//calling selectmethod
		//byindex
		sel.selectByIndex(9);
		Thread.sleep(2000);
		//ByValue Attribute
		sel.selectByValue("Data Analytics");
		Thread.sleep(2000);
		//By visible Text
		sel.selectByVisibleText("Engineering");
		Thread.sleep(2000);
		//By containsVisibleText
		sel.selectByContainsVisibleText("script");
		Thread.sleep(2000);
		
		List<WebElement> all=sel.getOptions();
		for(WebElement opt:all) {
			System.out.println(opt.getText());
		}
		

	}

}
