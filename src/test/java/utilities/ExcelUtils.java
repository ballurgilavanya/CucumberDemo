package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	public static FileInputStream file;
	public static XSSFWorkbook wb;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	
	public static int getRowCount(String filePath, String sheetname) throws IOException {
		file=new FileInputStream(filePath);
		wb=new XSSFWorkbook(file);
		sheet=wb.getSheet(sheetname);
		int rowCount=sheet.getLastRowNum();
		return(rowCount);
	}
	
	public static int getCellCount(String filePath, String sheetname, int column) throws IOException {
		file=new FileInputStream(filePath);
		wb=new XSSFWorkbook(file);
		sheet=wb.getSheet(sheetname);
		row=sheet.getRow(column);
		int cellCount=row.getLastCellNum();
		return cellCount;
	}
	
	public static String getCellData(String filePath, String sheetname, int rownum, int column) throws IOException {
		file=new FileInputStream(filePath);
		wb=new XSSFWorkbook(file);
		sheet=wb.getSheet(sheetname);
		row=sheet.getRow(rownum);
		cell=row.getCell(column);
		String data;
		try {
			data=cell.getStringCellValue();
		}
		catch(Exception e)
		{
			data="";
		}
		 return(data);
	}

}
