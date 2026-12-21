package com.qc.testng.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseIntegration{

	@BeforeMethod
	public void locateElement() {
		email = getActiveDriver().findElement(By.id("email"));
		email.clear();
		pass = getActiveDriver().findElement(By.id("password"));
		pass.clear();
		signin = getActiveDriver().findElement(By.id("submit"));
	}
	
	@Test(dataProvider = "loginData")
	public void doLogin(String testName, String uName, String uPass) {
		tName = testName;
		email.sendKeys(uName);
		pass.sendKeys(uPass);
		signin.click();
	}
	
	@AfterMethod
	public void doAssert() {
		String actResult = getActiveDriver().getTitle();
		String expResult;
		if(tName.equals("Both are valid")) {
			expResult = "Queue Codes | Dashboard";
			doLogout();
		}else {
			expResult = "Queue Codes | Log in";
		}
		Assert.assertEquals(actResult, expResult);
	}
	
	public void doLogout() {
		logout = getActiveDriver().findElement(By.id("hlogout"));
		logout.click();
	}
}
