package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class property_utility {

	public String ReadFileFromProperty(String key) throws Throwable {
		FileInputStream fis = new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\comData.properties");
		Properties p = new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;
		
	
	}
	
}
