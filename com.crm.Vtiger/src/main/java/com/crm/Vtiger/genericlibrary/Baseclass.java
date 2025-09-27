package com.crm.Vtiger.genericlibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.Vtiger.objectrepository.Homepage;
import com.Vtiger.objectrepository.LoginPage;

public class Baseclass {
public static 	WebDriver driver;
	FileUtils f=new FileUtils();
	SeleniumUtility s=new SeleniumUtility();
@BeforeSuite
public void databaseConnection()  {
	
	Reporter.log("database connected ",true);
}
@BeforeTest
public void launchbrowser() throws IOException {
	 driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	String url = f.readDataFromProperty("url");
	//driver.get(url);
	s.navigatetourl(driver, url);
	Reporter.log("launching the browser",true);
}
@BeforeMethod
public void logintoparticular() throws IOException {
	LoginPage l=new LoginPage(driver);
	String un=f.readDataFromProperty("username");
	String pw=f.readDataFromProperty("password");
	l.login(driver, un, pw);
	Reporter.log("login successfully",true);
}
@AfterMethod
public void logout() {
	Homepage h=new Homepage(driver);
	h.logout(driver);
	Reporter.log("logout ",true);
}
@AfterTest
public void browserclose() {
	s.closebrowser(driver);
	Reporter.log("broswer ",true);
}
@AfterSuite
public void databaseDisconnect() {
	Reporter.log("database disconnected",true);
}
}
