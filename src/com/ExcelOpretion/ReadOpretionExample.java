package com.ExcelOpretion;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadOpretionExample {

	public static void main(String[] args) throws IOException {
	
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\src\\com\\ExcelOpretion\\DataBase.xlsx");
				//1.Identify the Workbook in the excel
				XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
				
				//2.Identify the sheets in the workbook
				XSSFSheet workbookSheet=excelWorkbook.getSheet("Sheet1");
				
				//3.Identify the rows in the sheets
				XSSFRow SheetOfRow=workbookSheet.getRow(5);
				
				//4.Identify the cell in the row
				XSSFCell rowOfCell=SheetOfRow.getCell(1);
				
				//5.To read the data into cell
				String testData=rowOfCell.getStringCellValue();
				System.out.println(testData);
	}

}
