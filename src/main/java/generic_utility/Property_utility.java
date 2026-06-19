package generic_utility;

import java.io.FileInputStream;
import java.util.Properties;


public class Property_utility {
	
	public static String Readfrompropertyfile(String key) throws Throwable {
		FileInputStream plib =  new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\comData.properties");
		Properties prop = new Properties();
		prop.load(plib);
		return key;
	}
	
	
		
		
		

	}


