package Demo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Practice {
	@Test
	public void readData() throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/OrangeaHRM_Common_Data/commondata.properties");
		Properties prop=new Properties();
		prop.load(fis);
		 //Read
		 String URL=prop.getProperty("url");
		 String browser=prop.getProperty("browser");
		 String un=prop.getProperty("username");
		 String pwd=prop.getProperty("password");
		 
		 System.out.println("default user :"+un);
		 System.out.println("default browser :"+browser);
		 System.out.println("default url :"+URL);
		 System.out.println("default password :"+pwd);
		 
		 //write
		 FileOutputStream fos=new FileOutputStream("./src/test/resources/OrangeaHRM_Common_Data/write.properties");
		 prop.setProperty("candidateName", "Thomas");
		 prop.store(fos, null);
		 fos.close();
	}

}
