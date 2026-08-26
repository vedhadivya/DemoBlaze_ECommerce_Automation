package utility;

	import java.io.FileInputStream;
	import java.io.IOException;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class ExcelUtil {
		public  String getData(String SheetName, int row, int column) throws IOException  {
		FileInputStream file = new FileInputStream("./src/main/resources/credentials.xlsx");
		Workbook workbook = WorkbookFactory.create(file);
		Sheet sheet = workbook.getSheet(SheetName);
		String data = sheet.getRow(row).getCell(column).getStringCellValue();
		return data;
		}
	}


