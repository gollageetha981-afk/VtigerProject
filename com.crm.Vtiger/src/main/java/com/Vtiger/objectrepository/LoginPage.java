package com.Vtiger.objectrepository;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
@FindBy(name="user_name")
private WebElement untx;
@FindBy(name="user_password")
private WebElement pwtx;
@FindBy(id="submitButton")
private WebElement lgnbt;
public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public WebElement getUntx() {
	return untx;
}
public WebElement getPwtx() {
	return pwtx;
}
public WebElement getLgnbt() {
	return lgnbt;
}
//business logic
	public void login(WebDriver driver,String username,String password) throws IOException{
		LoginPage l=new LoginPage(driver);
		l.getUntx().sendKeys(username);
		l.getPwtx().sendKeys(password);
		l.getLgnbt().click();
	}


	}
	

