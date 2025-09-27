package com.crm.Vtiger.genericlibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility {
	
	public void  maximiseBrowser(WebDriver driver) {
	driver.manage().window().maximize();
	}
	public void implicitlywait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			
	}
	public void navigatetourl(WebDriver driver,String url) {
		
		driver.get(url);
	}
	public void mousehover(WebDriver driver,WebElement element) {
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
		
	}
	public void closebrowser(WebDriver driver) {
		driver.quit();
	}
	public void selectOptionByVaue(WebElement element, String value) {
		Select s=new Select(element);
		s.selectByValue(value);
		// TODO Auto-generated method stub
		
	}
	public void selectOptionByVisibleText(WebElement element,String value) {
		Select s=new Select(element);
		
		s.selectByVisibleText(value);
	}

}
