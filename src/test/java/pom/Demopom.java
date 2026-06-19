
package pom;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import pom_Pack.InstaLoginPOMPage;

public class Demopom {
	public static void main(String[] args) throws Throwable {
		WebDriver driver;
		
		FileInputStream fis = new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\data.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String Browser = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("username");
		String PW = prop.getProperty("pwd");
		
		if (Browser.equalsIgnoreCase("Chrome")) 
		{
			driver = new ChromeDriver();
		}	
		else if (Browser.equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver();
		}	
		else {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		
		InstaLoginPOMPage lp = new InstaLoginPOMPage(driver);	
		lp.InstaLoginMethod(UN,PW);
		driver.navigate().refresh();
		lp.InstaLoginMethod(UN,PW);
		
	}
		
		
		
	}


