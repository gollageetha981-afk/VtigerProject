package com.crm.Vtiger.genericlibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Report;
import com.aventstack.extentreports.observer.ExtentObserver;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ITestListenerImplementation extends Baseclass
implements ITestListener {
	ExtentReports report;
	ExtentTest test;
	

	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
	test=report.createTest(methodname);
	
	
		
	}

	

	@Override
	public void onTestSuccess(ITestResult result) {
		String name=result.getName();
		test.log(Status.PASS, name+"-->passes");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		 String name = result.getName();
		TakesScreenshot t=(TakesScreenshot)driver;
		File src=t.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshot/"+name+".png");
		ITestListener.super.onTestFailure(result);
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.log(Status.FAIL,name+"-->fail");
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		 String name=result.getName();
		test.log(Status.SKIP, name+"--->skip");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		JavaUtility jutil=new JavaUtility();
		String dateAndTime=jutil.getDateAndTime("dd-mm-yyyy hh-mm-ss");
		
		ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReports/reporter"+dateAndTime+".html"
				);
		reporter.config().setDocumentTitle("Vtiger report");
		reporter.config().setReportName("execution document");
		reporter.config().setTheme(Theme.DARK);
		report=new ExtentReports();
		
		report.attachReporter(reporter);
		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("os", "windows");
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("testengineer", "geetha");
		
				
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

	
	
	
	
}
