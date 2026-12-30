package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
     public String toReadDatafromExcel(String sheetname,int RowNo,int CellNo ) throws EncryptedDocumentException, IOException {
    	 FileInputStream fis=new FileInputStream("./src/test/resources/saucedemoExceldata.xlsx");
    	 Workbook wb = WorkbookFactory.create(fis);
    	 String data = wb.getSheet(sheetname).getRow(RowNo).getCell(CellNo).getStringCellValue();
    	 wb.close();
    	 return data;
     }
     
     public int toReadNumericDatafromExcel(String sheetname,int Rowno,int CellNo) throws EncryptedDocumentException, IOException {
    	 FileInputStream fis=new FileInputStream("./src/test/resources/saucedemoExceldata.xlsx");
    	 Workbook wb=WorkbookFactory.create(fis);
    	 int data = (int) wb.getSheet(sheetname).getRow(Rowno).getCell(CellNo).getNumericCellValue();
    	 wb.close();
    	 return data;
     }
}
