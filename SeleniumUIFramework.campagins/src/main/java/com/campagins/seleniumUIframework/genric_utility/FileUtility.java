package com.campagins.seleniumUIframework.genric_utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	FileInputStream fis;
	Properties prop;
	FileOutputStream fos;

	// Read
	public String getPropertyKeyvalue(String key) throws IOException {
		fis = new FileInputStream("./src/test/resources/campagins_CommonData/commonData.properties");
		prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;

	}

//	// write
//	public void setPropertyKeyValue(String Key, String Value) throws IOException {
//		fos = new FileOutputStream("./src/test/resources/OrangeaHRM_Common_Data/write.properties");
//		prop = new Properties();
//		prop.setProperty(Key, Value);
//		prop.store(fos, "Updated Common Data");
//		
//
//	}

}
