package com.Vtiger.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.crm.Vtiger.genericlibrary.SeleniumUtility;

public class OrganizationPage implements ITestListener {

@FindBy(xpath="//img[@title='Create Organization...']")
private WebElement icon;
@FindBy(name="industry")
private WebElement industry;
@FindBy(name="assigntype")
private WebElement assigntype;
@FindBy(name="accounttype")
private WebElement typeaaddress;
@FindBy(id="employees")
private WebElement employes;
@FindBy(id="bill_street")
private WebElement billstreet;
@FindBy(name="button")
private WebElement save;
@FindBy(name="button")
private WebElement cancel;



//initilization
public  OrganizationPage(WebDriver driver) {
PageFactory.initElements(driver, this);

}

public WebElement getIcon() {
	return icon;
}
public WebElement getIndustry() {
	return industry;
}
public WebElement getAssigntype() {
	return assigntype;
}
public WebElement getTypeaaddress() {
	return typeaaddress;
}
public WebElement getEmployes() {
	return employes;
}
public WebElement getBillstreet() {
	return billstreet;
}
public WebElement getSave() {
	return save;
}
public WebElement getCancel() {
	return cancel;
}
//business logic
public void runOrganization(WebDriver driver,String name,String value) {
	
	OrganizationPage o= new OrganizationPage(driver);
	o.getIcon().click();
	o.getIndustry().sendKeys(name);
	WebElement address1=o.getIndustry();
	SeleniumUtility s=new SeleniumUtility();
	s.selectOptionByVaue(address1,value);
	
}






}

	
	
	

