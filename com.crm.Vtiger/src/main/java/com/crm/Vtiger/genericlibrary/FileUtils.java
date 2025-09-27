package com.crm.Vtiger.genericlibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtils {

	public String readDataFromProperty(String key) throws IOException {
		
		FileInputStream f=new FileInputStream(IpathConstant.propertypath);
		Properties p=new Properties();
		p.load(f);
		String data = p.getProperty(key);
		return data;
		
		
	}
	public String readdatafromExcel(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream f=new FileInputStream(IpathConstant.excelpath);
		Workbook w=WorkbookFactory.create(f);
		String data=w.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
		
		
	}
	
	
	
}
