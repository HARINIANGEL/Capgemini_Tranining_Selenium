package com.demo.seleniumgrid.launchingbrowser;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LaunchingFireFox {
	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		FirefoxOptions option=new FirefoxOptions();
		option.addArguments("--start-maximized");
		WebDriver driver=new RemoteWebDriver(new URL("http://localhost:4444"),option);
		//navigate to an application
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(4000);
		driver.quit();
	}

}
