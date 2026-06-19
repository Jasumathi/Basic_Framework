package batch_execution;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class B1 {
	WebDriver driver = null;
	
	@Test
	public void icehrm() {
		driver = new ChromeDriver();
		driver.get("https://icehrm-open.gamonoid.com/login.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("admin");
		driver.findElement(By.xpath("//button[.='Log in ']")).click();

	}
	
	@Test
	public void demowebshop() {
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("jasumathis@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("jasumathis");

		
		}
}
