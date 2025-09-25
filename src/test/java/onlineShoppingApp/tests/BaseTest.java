package onlineShoppingApp.tests;

import java.net.MalformedURLException;
import java.net.URL;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseTest {
	
	AndroidDriver driver;
	
	
	public AndroidDriver configureDriver() throws MalformedURLException {
		UiAutomator2Options options = new UiAutomator2Options();
		options.setApp(System.getProperty("user.dir")+"/resources/General-Store.apk");
		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		return driver;
	}
	
	
	public void tearDown() {
		driver.quit();
	}
	

}
