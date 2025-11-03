package com.qa.opencart.tests;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.basePackage.BaseTest;
import com.qa.opencart.costants.AppConstants;




public class LoginPageTest extends BaseTest  {
	
	@Test
	public void loginPageTitleTest() {
		String actTitle= loginPage.getLoginPageTitle();
		//Assert.assertEquals(actTitle, "Account Login");
		Assert.assertEquals(actTitle, AppConstants.LOGIN_PAGE_TITLE);
	}
	@Test
	public void loginPageURLTest() {
		String actUrl=loginPage.getLoginPageURL();
		Assert.assertTrue(actUrl.contains(AppConstants.LOGIN_PAGE_PARTIAL_URL));
	}
	
	@Test
	public void forgotPwdLinkTest() {
		Assert.assertTrue(loginPage.isForgotLoginExists());
	}
	
	@Test
	public void logoExistTest() {
		Assert.assertTrue(loginPage.doesLogoExists());
	}
	
	@Test(priority=Integer.MAX_VALUE)
	public void loginTest() {
		String accPageTitle=loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		Assert.assertEquals(accPageTitle, AppConstants.ACCOUNT_PAGE_TITLE);
	}
	
}
