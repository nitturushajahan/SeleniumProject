package com.Cucumeber.PageObjects;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.cucumebr.BaseTest.BaseTest;

public class LoginPO extends BaseTest{
	
	

	@FindBy(xpath = "//button[@class='usernav-signin-button']")
	WebElement createAccount;
	
	@FindBy(xpath = "//input[@id='username']")
	WebElement username;
	
	@FindBy(xpath = "//input[@id='password']")
	WebElement password;
	
	@FindBy(xpath = "//*[@id='onetrust-accept-btn-handler']")
	WebElement cookie_popUp;
	

	public LoginPO() throws IOException {
		super();
		PageFactory.initElements(driver, this);
	}
	
	public void clickoncreateAccount() {
		createAccount.click();
	}
	
	public void ExistingUserLogin() {
		username.sendKeys(prop.getProperty("NzProd_username"));
		password.sendKeys(prop.getProperty("NzProd_password"));
	}
	
	public void cookieHandle() {
		cookie_popUp.click();
	}
	

}
