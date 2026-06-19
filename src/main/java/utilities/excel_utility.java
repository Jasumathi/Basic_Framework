package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excel_utility {

	public String readFromExcelFile(String SheetName, int row, int colno) throws Throwable {
		FileInputStream fis= new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\facebook.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		String data = wb.getSheet(SheetName).getRow(row).getCell(colno).getStringCellValue();
		wb.close();
		return data;
		
	}

}
