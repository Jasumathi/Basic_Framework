package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Dummy {

	public static WebDriver driver;

	@Test
	public void insta() {
		driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		}

	@Test
	public void netflix() {
		driver = new ChromeDriver();
		driver.get("https://www.netflix.com/in/");
		driver.manage().window().maximize();

	}

}