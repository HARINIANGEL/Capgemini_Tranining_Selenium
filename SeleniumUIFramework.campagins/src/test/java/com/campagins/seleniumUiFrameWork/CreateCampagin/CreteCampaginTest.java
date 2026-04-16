package com.campagins.seleniumUiFrameWork.CreateCampagin;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.campagins.seleniumUIframework.genric_utility.BaseClass;
import com.campagins.seleniumUIframework.genric_utility.ExcelUtility;
import com.campagins.seleniumUIframework.genric_utility.FileUtility;
import com.campagins.seleniumUIframework.genric_utility.WebDriverUtility;
import com.campagins.seleniumUIframework.object_repository.CreateCampaginPage;
import com.campagins.seleniumUIframework.object_repository.DashBoardPage;

public class CreteCampaginTest extends BaseClass{
	@Test
	public void createCampagin() throws EncryptedDocumentException, IOException {
		DashBoardPage dsp=new DashBoardPage(driver);
		CreateCampaginPage ccp=new CreateCampaginPage(driver);
		ExcelUtility eu=new ExcelUtility();
		FileUtility fu=new FileUtility();
		WebDriverUtility wdu=new WebDriverUtility(driver);
		
		dsp.clickCampaignLink();
		ccp.clickCreatcampagin();
		eu.loadExcelFile("./src/test/resources/campagins_createcampagins_TestScript/CampaginNameAndTarget.xlsx","CreateCAmpagin");
		ccp.setCampaignName(eu.getDataFromSingleCell(1, 0));
		ccp.setTargetSize(eu.getDataFromSingleCell(1, 1));
		ccp.clickCreateBtn();
		
	}

}
