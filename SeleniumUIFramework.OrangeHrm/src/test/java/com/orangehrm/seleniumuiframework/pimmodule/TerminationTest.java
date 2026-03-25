package com.orangehrm.seleniumuiframework.pimmodule;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.seleniumuiframework.generic_utility.BaseClass;
import com.orangehrm.seleniumuiframework.object_repository.DashBoardPage;
import com.orangehrm.seleniumuiframework.object_repository.PimPage;
import com.orangehrm.seleniumuiframework.object_repository.TerminationPage;

public class TerminationTest extends BaseClass {
	@Test
	public void addTerminationTest()
	{
		DashBoardPage dp=new DashBoardPage(driver);
		PimPage pim=new PimPage(driver);
		TerminationPage tp=new TerminationPage(driver);
		SoftAssert sa=new SoftAssert();
		
		dp.ClickPimLink();
		pim.clickConfigurationDropDown();
		pim.clickTerminationReasonsLink();
		tp.clickAddButton();
		tp.addReason("Retirementtt");
		
		List<WebElement> listOfReasons=driver.findElements(By.xpath("//div[@class='oxd-table-row oxd-table-row--with-border']"));
		for(WebElement rea: listOfReasons)
		{
			String reason=tp.getNameTextField().getText();
			sa.assertEquals(reason, rea.getText());
		}
		sa.assertAll();
	}

}
