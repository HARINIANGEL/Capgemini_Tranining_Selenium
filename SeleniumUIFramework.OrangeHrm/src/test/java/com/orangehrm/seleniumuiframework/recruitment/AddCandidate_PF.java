package com.orangehrm.seleniumuiframework.recruitment;

import com.orangehrm.seleniumuiframework.generic_utility.BaseClass;
import com.orangehrm.seleniumuiframework.object_repository.AddCandidatePage;
import com.orangehrm.seleniumuiframework.object_repository.RecruitementPage;
import com.orangehrm.seleniumuiframework.object_repository.candiatePage;

public class AddCandidate_PF extends BaseClass {
	public void addCandidate()
	{
		RecruitementPage rp=new RecruitementPage(driver);
		candiatePage cp=new candiatePage(driver);
		AddCandidatePage acp=new AddCandidatePage(driver);
		
		dsp.clickRecruitmentLink();
		rp.clickVacancyLink();
		cp.clickAddButton();
		
		acp.addCandidateDetails("Sherlock", "Geniuss", "Holmes", null, null, null, null);
	}

}
