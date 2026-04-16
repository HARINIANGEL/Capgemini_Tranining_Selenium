package Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Pages.CartPage;
import Pages.InventoryPage;
import Pages.LoginPage;
import Pages.inventoryItemPage;

public class Pages {
	public static LoginPage lp;
	public static InventoryPage IP;
	public static inventoryItemPage ITP;
	public static CartPage Cp;
	
	public static void loadAllPages(WebDriver driver) {
		lp=PageFactory.initElements(driver, LoginPage.class);
		IP=PageFactory.initElements(driver, InventoryPage.class);
		ITP=PageFactory.initElements(driver, inventoryItemPage.class);
		Cp=PageFactory.initElements(driver, CartPage.class);
	}

}
