package Demoworkshop.java;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import pom_Pack.DemowebshopPage;
import utilities.excel_utility;
import utilities.java_utility;
import utilities.property_utility;

public class demoMaleReg {

	public static void main(String[] args) throws Throwable {
		WebDriver driver;
	
		//Creating the objects of utilities
		property_utility plib = new property_utility();
		excel_utility elib = new excel_utility();
		java_utility jlib = new java_utility();
		
		//Reading common data
		String Browser = plib.ReadFileFromProperty("browser");
		String URL = plib.ReadFileFromProperty("url");
		
		
		//Java utility
		int randno=jlib.getRandomNumber();
		
		//Reading the test data
		String fn = elib.readFromExcelFile("Demoworkshop", 1, 0);
		String ln = elib.readFromExcelFile("Demoworkshop", 1, 1);
		String temp = elib.readFromExcelFile("Demoworkshop", 1, 2);
		String email = temp+randno+"@gmail.com";
		String pwd = elib.readFromExcelFile("Demoworkshop", 1, 3);
		String cnfpwd = elib.readFromExcelFile("Demoworkshop", 1, 3);

		//Launch the browser
		
		if(Browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
			else if (Browser.equalsIgnoreCase("Edge")) {
				driver = new EdgeDriver();
			}
				else {
					driver = new FirefoxDriver();
				}	
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
	
	
	DemowebshopPage reg = new DemowebshopPage(driver);
	reg.PDMale(fn, ln, email, pwd, cnfpwd); 
	
		}
}


