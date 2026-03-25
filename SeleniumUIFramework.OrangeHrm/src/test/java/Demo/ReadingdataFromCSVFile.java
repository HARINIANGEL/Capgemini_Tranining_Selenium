
package Demo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.orangehrm.seleniumuiframework.object_repository.LoginPage;

public class ReadingdataFromCSVFile {
	@Test
	public void readCsvData() throws IOException {
		String line="";
		String split=",";
		BufferedReader br=new BufferedReader(new FileReader("./src/test/resources/OrangeaHRM_Common_Data/Sample.csv"));
		while((line=br.readLine())!=null) {
			String data[]=line.split(",");
			String key = data[0];
			String value = data[1];
           
            System.out.println(key);
            System.out.println(value);
            
            WebDriver driver=new ChromeDriver();
            LoginPage lp=new LoginPage(driver);
            driver.manage().window().maximize();
            if(key.contains("url")) {
            	driver.get(value);
            }
            if(key.contains("username")) {
            	driver.get(value);
            }
            

		}
	   
	} 

}
