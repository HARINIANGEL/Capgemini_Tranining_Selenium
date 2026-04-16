package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class inventoryItemPage {
	@FindBy(xpath = "//button[text()='Add to cart']")
	private WebElement addtocart;

	public WebElement getAddtocart() {
		return addtocart;
	}

}
