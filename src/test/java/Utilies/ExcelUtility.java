package Utilies;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
public  void excellsheet() throws IOException  {
	FileInputStream fs=new FileInputStream("C:\\Users\\RD\\Desktop\\Admin.xlsx");
XSSFWorkbook wb=new XSSFWorkbook(fs);
XSSFSheet sheet=wb.getSheet("sheet1");
XSSFRow row=sheet.getRow(0);
XSSFCell cell=row.getCell(0);
int rows=sheet.getLastRowNum();
int cols=sheet.getRow(0).getLastCellNum();
for(int i=0;i<4;i++) {
String testdata=sheet.getRow(1).getCell(i).getStringCellValue();

}
}
}