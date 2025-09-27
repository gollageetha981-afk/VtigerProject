package com.Vtiger.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.Vtiger.genericlibrary.SeleniumUtility;

public class Homepage {
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement imgaddress;
	@FindBy(linkText = "Sign Out")
	private WebElement signout;
	
	@FindBy(linkText = "Organizations")
	private WebElement organizations;
	@FindBy(linkText = "Contacts")
	private WebElement contacts;
	@FindBy(linkText = "Opportunities")
	private WebElement opportunities;
	
	
	
	//initilization
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//utilization
	public WebElement getImgAddress() {
		return imgaddress;
		
	}
	public WebElement getSignout() {
		return signout;
		
	}
	public WebElement getOrganizations() {
		return organizations;
	}
	public WebElement getContacts() {
		return contacts;
	}
	public WebElement getOpportunities() {
		return opportunities;
	}
	//business logic
	public void logout(WebDriver driver) {
		Homepage h=new Homepage(driver);
			WebElement element=h.getImgAddress();
			SeleniumUtility s=new SeleniumUtility();
			s.mousehover(driver,element);
			h.getSignout().click();
		}
	/*public void clickOrganization(WebDriver driver) {
		// TODO Auto-generated method stub
		
	}*/
	public void clickOrganization(WebDriver driver) {

Homepage h=new Homepage(driver);
		h.getOrganizations().click();
	}
	}
	

