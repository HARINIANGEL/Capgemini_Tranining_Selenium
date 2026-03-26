package com.orangehrm.seleniumuiframework.recruitment;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.seleniumuiframework.generic_utility.ActionHelper;
import com.orangehrm.seleniumuiframework.generic_utility.BaseClass;
import com.orangehrm.seleniumuiframework.generic_utility.ExcelUtility;
import com.orangehrm.seleniumuiframework.generic_utility.JavaUtility;
import com.orangehrm.seleniumuiframework.object_repository.AddVacancypage;
import com.orangehrm.seleniumuiframework.object_repository.RecruitementPage;
import com.orangehrm.seleniumuiframework.object_repository.VacanciesPage;

public class CreateVacancyTest extends BaseClass {
	// WebDriver driver=null;
	@Test
	public void addVacancy() throws EncryptedDocumentException, IOException {
		ExcelUtility eu = new ExcelUtility();
		RecruitementPage rp = new RecruitementPage(driver);
		VacanciesPage vp = new VacanciesPage(driver);
		AddVacancypage addvp = new AddVacancypage(driver);
		ActionHelper ah = new ActionHelper(driver);
		JavaUtility ju=new JavaUtility();
		String random=ju.getRandomValue();
		SoftAssert sa=new SoftAssert();

		dsp.clickRecruitmentLink();
		rp.clickVacancyLink();
		vp.clickAddbutton();
		// addvp.setVacancyNameTextField("tertghnm");
		eu.loadExcelFile(
				"./src/test/resources/OrangeHRM_TestScriptData/OrangeHrm_Recruitement_vacancy_testScript/VacancyAndData.xlsx",
				"addvacancy");
		addvp.setVacancyNameTextField(eu.getDataFromSingleCell(1, 1)+random);
		ah.navigateDropDown(addvp.getJobTitle(), 2, 4);
		// addvp.setDescriptionTextField("vacant job");
		addvp.setDescriptionTextField(eu.getDataFromSingleCell(1, 2));
		ah.scrollDownAutoSuggestions(addvp.getHiringManagerTextField(), "Ra", 4, 2);
		// addvp.setNoOfPositionsTextField("10");
		addvp.setNoOfPositionsTextField(eu.getDataFromSingleCell(1, 3));
		addvp.setSaveBtn();
		List<WebElement>  validationVacancyName = driver.findElements(By.xpath("//div[@class='oxd-table-row oxd-table-row--with-border']"));
		for(WebElement vacancyName:validationVacancyName) {
			String name=vacancyName.getText();
			sa.assertEquals(name,eu.getDataFromSingleCell(1, 3));
			if(name==eu.getDataFromSingleCell(1, 3)) {
				System.out.println("true");
				Reporter.log("Test case status: pass",true);
			}else {
				System.out.println("fail");
				Reporter.log("Test case status: fail",true);
			}
		}

	}

}
