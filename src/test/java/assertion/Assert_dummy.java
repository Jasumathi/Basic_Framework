
package assertion;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assert_dummy {

	@Test
	public void soft_assert() {
		String title ="Instagram";
		SoftAssert s = new SoftAssert();
		System.out.println("Started");
		s.assertEquals(title, "facebook");
		System.out.println("Ended");
		s.assertAll();

	}
	@Test
	public void hard_asset() {
		String actual_title = "facebook";
		System.out.println("Started");
		assertEquals(actual_title, "Instagram");
		System.out.println("Ended"); 		
	}
}
