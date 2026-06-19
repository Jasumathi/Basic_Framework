package pom_Pack;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Insta_login {

	public static void main(String[] args) throws Throwable {
		WebDriver driver;

		FileInputStream fis = new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\data.properties");
		Properties p = new Properties();
		p.load(fis);
		
		
		String Browser = p.getProperty("browser");
		String URL = p.getProperty("url");
		System.out.println(URL);


		String UN = p.getProperty("username");
		String PWD = p.getProperty("pwd");
		
		
		if (Browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		} else
		{
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.name("email")).sendKeys(UN);
		driver.findElement(By.name("pass")).sendKeys(PWD);
		 
	}

}
