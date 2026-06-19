package test;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dp_Excel {
		
	@Test(dataProvider = "loginDetails1")
	public void login(String un, String pw) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// login into instagram
		driver.get("https://www.instagram.com/");
		driver.findElement(By.name("email")).sendKeys(un);
		driver.findElement(By.name("pass")).sendKeys(pw);
		driver.findElement(By.xpath("//div[@aria-label='Log In']")).click();
		Thread.sleep(2000);
		driver.quit();
	}

	@DataProvider
	public Object[][] loginDetails1() throws Throwable{
	FileInputStream fis = new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\facebook.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet2");
	int rowcount=sh.getLastRowNum();
	Object[][] objarr=new Object[rowcount][2];
	for (int i = 0; i < rowcount; i++) {
		objarr[i][0] = sh.getRow(i+1).getCell(0).getStringCellValue();
		objarr[i][1] = sh.getRow(i+1).getCell(1).getStringCellValue();
			}
	return objarr;
	}
}
