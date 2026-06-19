import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DemoExcel {

	public static void main(String[] args) throws IOException {
		//Step 1:
		FileInputStream fis = new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\facebook.xlsx");
		
		//Step 2:
		Workbook wb = WorkbookFactory.create(fis);
		
		//Step 3:
		Sheet sheet = wb.getSheet("Sheet1");
		
		//Step 4:
		Row row = sheet.getRow(1);
		
		//Step 5:
		Cell c1 = row.getCell(0);
		
		//Step 6:
		String v1 = c1.getStringCellValue();
		String v2 = sheet.getRow(1).getCell(1).getStringCellValue();
		String v3 = sheet.getRow(1).getCell(2).getStringCellValue();

		//Step 7:
		
		wb.close();
		
		System.out.println("First Name===>"+v1);
		System.out.println("Middle Name===>"+v2);
		System.out.println("Last Name===>"+v3);
	}

}
