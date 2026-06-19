package Demoworkshop.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import pom_Pack.DemowebshopPage;
import utilities.excel_utility;
import utilities.java_utility;
import utilities.property_utility;

public class demoFemReg {
public static void main(String[] args) throws Throwable {
	WebDriver driver;
	
	//Creating the object for utilities
	property_utility plib = new property_utility();
	excel_utility elib = new excel_utility();
	java_utility jlib = new java_utility();
	
	//Read common data
	String Browser = plib.ReadFileFromProperty("browser");
	String URL = plib.ReadFileFromProperty("url");
	
	//Java utility file
	int randomNumber = jlib.getRandomNumber();
	
	//Read the data from excel
	String fn = elib.readFromExcelFile("Demoworkshop", 2, 0);
	String ln = elib.readFromExcelFile("Demoworkshop", 2, 1);
	String temp = elib.readFromExcelFile("Demoworkshop", 2, 2);
	String email = temp+randomNumber+"@gmail.com";
	String pwd = elib.readFromExcelFile("Demoworkshop", 2, 3);
	String cnfpwd = elib.readFromExcelFile("Demoworkshop", 2, 4);

	//Launch the browser
	
	if (Browser.equalsIgnoreCase("Chrome")) {
		driver = new ChromeDriver();
	}
	else if (Browser.equalsIgnoreCase("Edge")) {
		driver = new EdgeDriver();
	}
	else {
		driver = new FirefoxDriver();
	}
	driver.manage().window().maximize();
	driver.get(URL);
	
	DemowebshopPage reg= new DemowebshopPage(driver);
	reg.PDFemale(fn, ln, email, pwd, cnfpwd);
}
}
