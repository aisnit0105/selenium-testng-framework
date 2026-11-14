package dataproviders;

import org.testng.annotations.DataProvider;

public class LoginData {
	@DataProvider(name="invalidLoginData")
	public Object[][] invalidLoginData(){
		return new Object[][] {
			{"wronguser","wrongpass"},
			{"","somepass"},
			{"some",""}
		};
	}

}
