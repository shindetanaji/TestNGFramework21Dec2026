package com.qc.testng.tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterTest extends BaseIntegration{

	@BeforeMethod
	public void locateElement() {
		String title = getActiveDriver().getTitle();
		if(title.equals("Queue Codes | Log in")) {
			regPageLink = getActiveDriver().findElement(By.linkText("Register a new membership"));
			regPageLink.click();
		}
		rName = getActiveDriver().findElement(By.id("name"));
		rName.clear();
		rMobile = getActiveDriver().findElement(By.id("mobile"));
		rMobile.clear();
		rEmail = getActiveDriver().findElement(By.id("email"));
		rEmail.clear();
		rPass = getActiveDriver().findElement(By.id("password"));
		rPass.clear();
		rSubmit = getActiveDriver().findElement(By.xpath("//*[@type='submit']"));
	}
	
	@Test(dataProvider = "registerData")
	public void doRegister(String testName, String uName, String uMobile, String uEmail, String uPass) {
		tName = testName;
		rName.sendKeys(uName);
		rMobile.sendKeys(uMobile);
		rEmail.sendKeys(uEmail);
		rPass.sendKeys(uPass);
		rSubmit.click();
	}
	
	@AfterMethod
	public void doAssert() {
		String actResult = null, expResult = null;
		if(tName.equals("All are valid")) {
			Alert alt = getActiveDriver().switchTo().alert();
			actResult = alt.getText();
			expResult = "User registered successfully.";
			alt.accept();
		}else {
			actResult = getActiveDriver().getTitle();
			expResult = "Queue Codes | Registration Page";
		}
		Assert.assertEquals(actResult, expResult);
	}
}
