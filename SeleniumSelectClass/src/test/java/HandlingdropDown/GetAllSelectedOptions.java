package HandlingdropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllSelectedOptions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(3000);
		
		WebElement listbox=driver.findElement(By.id("cars"));
		Select sel=new Select(listbox);
		sel.selectByVisibleText("Opel");
		
		sel.selectByVisibleText("Audi");
		sel.selectByVisibleText("Volvo");
		System.out.println(sel.getFirstSelectedOption().getText());
		Thread.sleep(3000);
		
		List<WebElement> allopt=sel.getOptions();
		for(WebElement opt:allopt) {
			System.out.println(opt.getText());
		}

	}

}
