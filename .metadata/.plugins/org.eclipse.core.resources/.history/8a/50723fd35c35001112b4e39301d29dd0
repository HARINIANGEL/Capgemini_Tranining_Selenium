package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InventoryPage {
	@FindBy(id = "react-burger-menu-btn")
	private WebElement menu_btn;
	
	@FindBy(id="logout_sidebar_link")
	private WebElement logout;
	
	@FindBy(id="shopping_cart_container")
	private WebElement cartIcon;

	public WebElement getMenu_btn() {
		return menu_btn;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getCartIcon() {
		return cartIcon;
	}
	
	public void logoutApp() {
		menu_btn.click();
		logout.click();
	}
	
	public void ClickOnProduct(WebDriver driver,String productName) {
		driver.findElement(By.xpath("//div[.='"+productName+"']")).click();
	}

}
