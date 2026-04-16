
package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage {
	
	@FindBy(className = "inventory_item_name")
	private WebElement itemInfo;
	
	@FindBy(xpath="//button[text()='Remove']")
	private WebElement Remove;

	public WebElement getItemInfo() {
		return itemInfo;
	}

	public WebElement getRemove() {
		return Remove;
	}
}
