package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ixigo {

	@Test
	public void test()
	{
		WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://www.ixigo.com/flights");
        
        WebElement fromLabel=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='From']")));
        fromLabel.click();
        //driver.findElement(By.xpath("//span[text()='From']")).click();
        String source="Delhi";
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='From']/..//input"))).sendKeys(source, Keys.ENTER);
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(.,'"+source+"')]"))).click();
	}
}
