package android.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.appium.java_client.android.AndroidDriver;

public class FormPage {
	
	AndroidDriver driver;
	
	public FormPage(AndroidDriver driver) {
		this.driver = driver;
	}

	private By userNameTextBox = By.id("com.androidsample.generalstore:id/nameField");
	private By maleOptionRadioButton = By.id("com.androidsample.generalstore:id/radioMale");
	private By femaleOptionRadioButton = By.id("com.androidsample.generalstore:id/radioFemale");
	private By letsShopButton = By.xpath("//android.widget.Button[contains(@text,'Shop')]");
	private By productPageHeader = By.id("com.androidsample.generalstore:id/toolbar_title");
	
	public void fillForm(String userName, String genderOtion) {
		waitForElementToAppear(userNameTextBox);
		driver.findElement(userNameTextBox).sendKeys(userName);
		driver.hideKeyboard();
		if(genderOtion.equals("male"))
			driver.findElement(maleOptionRadioButton).click();
		else
			driver.findElement(femaleOptionRadioButton).click();
		
		driver.findElement(letsShopButton).click();
		waitForElementToAppear(productPageHeader);
		String productPageHeaderString = driver.findElement(productPageHeader).getText();
		Assert.assertEquals(productPageHeaderString, "Products");
	}
	
	public void waitForElementToAppear(By element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(element));
		
	}
}
