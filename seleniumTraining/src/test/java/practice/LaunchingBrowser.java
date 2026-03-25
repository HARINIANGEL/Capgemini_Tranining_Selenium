package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class LaunchingBrowser {
	public static void main(String[] args) {
		 String bro="firefox";
		 WebDriver driver=null;
		 if(bro.contains("chrome")) {
			 driver=new ChromeDriver();
		 }else if(bro.contains("edge")) {
			 driver=new EdgeDriver();
		 }else if(bro.contains("firefox")) {
			 driver=new FirefoxDriver();
		 }
	}
}
