package Demo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginUsingJsonOR {
	@Test
	public void LogIn() throws IOException {
		// Reading the JSON File
		String data = new String(Files.readAllBytes(Paths.get("./src/main/resources/ObjectRepository/LoginPage.json")));
		JSONObject obj = new JSONObject(data);
		JSONObject loginpage = obj.getJSONObject("login");
		// Extracting the data to check
		String usertxtField = loginpage.getString("un");
		String passwordTxtField = loginpage.getString("pass");
		String loginbtn = loginpage.getString("loginbutton");
		// Splitting the String Values to use in locator
		String[] userLoc = usertxtField.split(":");
		String[] passLoc = passwordTxtField.split(":");
		String[] loginbtnLoc = loginbtn.split(":");
		
		//Test Script
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//username
		if(userLoc[0].equals("name")) {
			driver.findElement(By.name(userLoc[1])).sendKeys("Admin");
		}
		//password
		if(passLoc[0].equals("name")) {
			driver.findElement(By.name(passLoc[1])).sendKeys("admin123");
		}
		//loginBtn
		if(loginbtnLoc[0].equals("cssSelector")) {
			driver.findElement(By.name(loginbtnLoc[1])).click();
		}



	}

}
