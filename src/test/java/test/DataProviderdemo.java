package test;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class DataProviderdemo {
	

		@Test(dataProvider = "loginDetails")
		public void login(String un, String pw) {
			System.out.println(un+"===="+pw);
		}	
		@DataProvider
public Object[][] loginDetails() {
	Object[][] objarr= new Object[3][2];
	
	objarr[0][0]= "jasumathi";
	objarr[0][1]= "jasumathi@123";
	objarr[1][0]= "sathish";
	objarr[1][1]= "sathish@123";
	objarr[2][0]= "ramya";
	objarr[2][1]= "ramya@123";

	return objarr;	
}

	}

	

	



