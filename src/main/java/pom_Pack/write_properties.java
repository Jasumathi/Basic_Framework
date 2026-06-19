package pom_Pack;
import java.io.FileOutputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;


public class write_properties {

	public static void main(String[] args) throws Throwable {
		WebDriver driver;
		
		Properties prop = new Properties();
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\properties.properties");
		prop.setProperty("browser", "Chrome");
		prop.setProperty("url", "https://business.facebook.com/signup");
		prop.setProperty("username", "jasumathi");
		prop.setProperty("password", "jasumathi@123");
		prop.store(fos, "TestData");
		
	}

}
