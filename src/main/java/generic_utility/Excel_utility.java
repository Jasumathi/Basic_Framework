package generic_utility;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel_utility {

	public String ReadFromExcelFile (String SheetName, int rowno, int cellno) throws Throwable {
		FileInputStream fis= new FileInputStream("C:\\Users\\jasum\\OneDrive\\Desktop\\facebook.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		 String data = wb.getSheet(SheetName).getRow(rowno).getCell(cellno).getStringCellValue();
		 wb.close();
		 return data;

	}

}
