package com.qa.automationTesting.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Factory 
{
    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;
    String browserName="chrome";
    
	public Page init(String browserNames)
	{
		browserName=browserName.equals(null)?browserName:browserNames;
		playwright=Playwright.create();
		switch(browserName.toLowerCase())
		{
		case "chrome":
			browser=playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false));
			break;
		case "chromium":
			browser=playwright.chromium().launch(new LaunchOptions().setHeadless(false));			
			break;
		case "edge":
			browser=playwright.chromium().launch(new LaunchOptions().setChannel("msedge").setHeadless(false));
			break;
		case "safari":
			browser=playwright.webkit().launch(new LaunchOptions().setHeadless(false));
			break;
		case "firefox":
			browser=playwright.firefox().launch(new LaunchOptions().setHeadless(false));
			break;
		default:
			System.out.println("Invalid browser Name");
		
			
		}
	 BrowserContext context=browser.newContext();
	 Page page=context.newPage();
	 page.navigate("https://demo.automationtesting.in/");
	 return page;
		
	}
	
	public static List<HashMap<String,String>> readExcel(String MethodName,String SheetName) throws IOException
	{
	File file=Paths.get("./src/test/resource/TestData/testData.xlsx").toFile();
		FileInputStream fis=new FileInputStream(file);
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet(SheetName);
		XSSFRow headers=sheet.getRow(0);
		int totalNumberOfRows=sheet.getPhysicalNumberOfRows();
		DataFormatter formatter=new DataFormatter();
		List<HashMap<String,String>> data=new ArrayList<>();
		for(int i=1;i<totalNumberOfRows;i++)
		{
			XSSFRow row=sheet.getRow(i);
			if(row.equals(null))
			{
				continue;
			}
		if(formatter.formatCellValue(row.getCell(0)).equals(MethodName))
		{
			
			HashMap<String,String> rowData=new HashMap<>();
			for(int j=0;j<row.getPhysicalNumberOfCells();j++)
			{
				String Key=formatter.formatCellValue(headers.getCell(j));
				String value=formatter.formatCellValue(row.getCell(j));
				rowData.put(Key, value);
				
				
			}
			data.add(rowData);
			
		}
		}
			
		return data;
		
	}
	
	
}
