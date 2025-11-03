package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//every page method retur something this is rule 
public class LoginPage {
	private WebDriver driver;
	
	//1 private by locators page objects
	private By email_ipBox=By.id("input-email");
	private By pwd_Box=By.id("input-password");
	private By login_btn=By.xpath("//input[@value='Login']");
	private By forgotPwd_link=By.linkText("Forgotten Password");
	private By logo_img=By.cssSelector("img.img-responsive");
	
	
	
	
	
	
	//page constructor
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	
	
	//public page actions/methods
	public String  getLoginPageTitle() {
		String title=driver.getTitle();
		System.out.println("Title of current page is "+title);
		return title;
	}
	
	public String  getLoginPageURL() {
		String url=driver.getCurrentUrl();
		System.out.println("Title of current page is "+url);
		return url;
	}
	public boolean  isForgotLoginExists() {
		return driver.findElement(forgotPwd_link).isDisplayed();
	}
	public String doLogin(String userName,String pwd)  {
		
		driver.findElement(email_ipBox).sendKeys(userName);
		driver.findElement(pwd_Box).sendKeys(pwd);
		driver.findElement(login_btn).click();
		String accPageTitle=driver.getTitle();
		System.out.println("acc page title is "+accPageTitle);
		return accPageTitle;
	}
	
	public boolean doesLogoExists() {
		return driver.findElement(logo_img).isDisplayed();
	}
	
	

}
