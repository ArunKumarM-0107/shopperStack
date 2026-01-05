package com.shopperstack.generic.utility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {

	public String readData(String key) throws Throwable {
		FileInputStream fis = new FileInputStream("./src/main/resources/shopperstackConfiguration.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String data = prop.getProperty(key);
		return data;
	}

}
