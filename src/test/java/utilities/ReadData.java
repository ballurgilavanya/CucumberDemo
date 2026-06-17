package utilities;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class ReadData {
	public static void main(String[] args) throws Exception {
	FileInputStream file=new FileInputStream(System.getProperty("user.dir") +"\\testData\\Opencart_LoginData.xlsx");
	XSSFWorkbook workbook=new XSSFWorkbook(file);
	XSSFSheet sheet=workbook.getSheet("Sheet1");
   int totalRows=sheet.getLastRowNum();
   int totalCells=sheet.getRow(0).getLastCellNum();
   
   System.out.println(totalRows);
   System.out.println(totalCells);
   
  for(int r=0; r<=totalRows; r++)
  {
   XSSFRow CurrentRow=sheet.getRow(r);
   	  for(int c=0; c<totalCells; c++)
	 {
	   XSSFCell cell = CurrentRow.getCell(c);
	   System.out.println(cell.toString());
	  }
   }
}
}

