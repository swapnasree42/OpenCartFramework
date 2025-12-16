package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name = "LoginTestData")
	public static String[][] getData() throws IOException {
		
		String excelPath = ".\\TestData\\OpenCart_Login_TestData.xlsx";
		ExcelUtility excelUtility = new ExcelUtility(excelPath);
		
		int totalRows = excelUtility.getRowCount("Sheet1");
		int totalColumns = excelUtility.getCellCount("Sheet1", 1);
		
		String[][] loginData = new String[totalRows][totalColumns];
		
		for(int i=1; i<=totalRows; i++) {
			for(int j=0; j<totalColumns; j++) {
				loginData[i-1][j] = excelUtility.getCellData("Sheet1", i, j); 
			}
		}
		return loginData;
	}
}
