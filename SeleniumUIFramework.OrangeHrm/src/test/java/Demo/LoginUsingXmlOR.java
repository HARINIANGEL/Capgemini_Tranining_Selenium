package Demo;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.xml.sax.SAXException;
import org.w3c.dom.*;

public class LoginUsingXmlOR {
	@Test
	public void login() throws SAXException, IOException, ParserConfigurationException {
		// Read data from xml file
		org.w3c.dom.Document file = DocumentBuilderFactory.newInstance().newDocumentBuilder()
				.parse(new File("./src/main/resources/ObjectRepository/LoginPage.xml"));
		// Fetching the String values
		String username = file.getElementsByTagName("UsernameField").item(0).getTextContent();
		String password = file.getElementsByTagName("PasswordField").item(0).getTextContent();
		String loginBtn = file.getElementsByTagName("loginButton").item(0).getTextContent();

		// Splitting The Locator AndVAlue
		String userLoc = username.split(":")[0];
		String userLocValue = username.split(":")[1];
		String passLoc = password.split(":")[0];
		String passLocValue = password.split(":")[1];
		String loginLoc = loginBtn.split(":")[0];
		String loginLocValue = loginBtn.split(":")[1];

		// Test Script
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// username
		if (userLoc.equals("name")) {
			driver.findElement(By.name(userLocValue)).sendKeys("Admin");
		}
		// password
		if (passLoc.equals("name")) {
			driver.findElement(By.name(passLocValue)).sendKeys("admin123");
		}
		// loginBtn
		if (loginLoc.equals("cssSelector")) {
			driver.findElement(By.name(loginLocValue)).click();
		}

	}

}
