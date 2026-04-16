package Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Pages.BookingPage;
import Pages.OneWayFlightPage;
import Pages.PassangerDetailsPage;
import Pages.PaymentPage;

public class Pages {
	public static OneWayFlightPage OFP;
	public static BookingPage BP;
	public static PassangerDetailsPage PDP;
	public static PaymentPage PP;
	 
	public static void loadAllPages(WebDriver driver) {
		OFP=PageFactory.initElements(driver,OneWayFlightPage.class);
		BP=PageFactory.initElements(driver,BookingPage.class);
		PDP=PageFactory.initElements(driver,PassangerDetailsPage.class);
		PP=PageFactory.initElements(driver,PaymentPage.class);
	}

}
