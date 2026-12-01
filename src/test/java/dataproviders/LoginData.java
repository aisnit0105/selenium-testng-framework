package dataproviders;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import utils.ExcelReader;

public class LoginData {
	@DataProvider(name="invalidLoginData")
	public Object[][] invalidLoginData(){
		return new Object[][] {
			{"wronguser","wrongpass"},
			{"","somepass"},
			{"some",""}
		};
	}
	
	@DataProvider(name = "excelLoginData")
	public Object[][] getExcelLoginData() throws IOException {
	    return ExcelReader.getExcelData();
	}
}




