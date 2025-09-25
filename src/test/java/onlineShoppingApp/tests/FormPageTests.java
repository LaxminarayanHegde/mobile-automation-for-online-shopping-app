package onlineShoppingApp.tests;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import android.pageObjects.FormPage;
import io.appium.java_client.android.AndroidDriver;



public class FormPageTests extends BaseTest{
	
	AndroidDriver driver;
	@Test
	public void veriyFormFillingFunctionality() throws MalformedURLException{
		driver = configureDriver();
		FormPage formPage = new FormPage(driver);
		formPage.fillForm("Random Tester", "male");
		driver.quit();
	}

}
