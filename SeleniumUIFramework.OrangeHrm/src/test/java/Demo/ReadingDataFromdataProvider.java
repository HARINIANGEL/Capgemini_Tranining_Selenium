package Demo;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadingDataFromdataProvider{                 //parameterization
	@DataProvider(name = "SampleData")
	Object[][] getData() {
		return new Object[][] { { "Browser", "Chrome" ,"1"}, { "username", "Admin","2" }, { "password", "admin123","3" }, };

	}
	
	@DataProvider(name = "SampleData-1")
	Object[][] getData1() {
		return new Object[][] { { "Browser", "firefox" ,"1"}, { "username", "user","2" }, { "password", "user123","3" }, };

	}

	@Test(dataProvider = "SampleData-1")
	public void readingFromDataProvider(String Key, String Value,String data) {
		System.out.println("My Key is :" + Key + "========>>My Value is:" + Value+" ===>>And the data is:"+data);
	}

}
