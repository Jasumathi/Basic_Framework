import java.io.FileInputStream;
	import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Data_driven {

	public static void main(String[] args) throws Throwable {
		WebDriver driver;
		
		
		FileInputStream pfis = new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\properties.properties");
		Properties prop =  new Properties();
		prop.load(pfis);

		String Browser = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		System.out.println(URL);
		
		//Reading data from excel file
		FileInputStream efis = new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\facebook.xlsx");
		Workbook wb = WorkbookFactory.create(efis);
		String fn = wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		String surname= wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		String mNo = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		String pw = wb.getSheet("Sheet1").getRow(1).getCell(3).getStringCellValue();
		wb.close();
		
		if(Browser.equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(Browser.equalsIgnoreCase("Edge")) 
		{
			driver = new EdgeDriver();
		}
		else
		{
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		
		driver.findElement(By.name("firstname")).sendKeys(fn);
		driver.findElement(By.name("lastname")).sendKeys(surname);
		driver.findElement(By.name("reg_email__")).sendKeys(mNo);
		driver.findElement(By.name("reg_passwd__")).sendKeys(pw);
		
		
		}
	}


