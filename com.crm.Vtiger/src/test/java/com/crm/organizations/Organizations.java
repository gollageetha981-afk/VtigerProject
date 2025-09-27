package com.crm.organizations;



import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Vtiger.objectrepository.Homepage;
import com.Vtiger.objectrepository.OrganizationPage;
import com.crm.Vtiger.genericlibrary.Baseclass;
import com.crm.Vtiger.genericlibrary.FileUtils;
import com.crm.Vtiger.genericlibrary.ITestListenerImplementation;
import com.crm.Vtiger.genericlibrary.JavaUtility;
@Listeners(ITestListenerImplementation.class)
public class Organizations  extends  Baseclass{
	@Test
	
	
	public void runorganization() throws EncryptedDocumentException,IOException{
		
		Homepage h=new Homepage(driver);
		h.clickOrganization(driver);
		OrganizationPage o=new OrganizationPage(driver);
		FileUtils f=new FileUtils();
		JavaUtility jutil=new JavaUtility();
		int ran=jutil.getRandom(25);
		
		String name=f.readdatafromExcel("orgdata", 1, 1);
		o.runOrganization(driver, name+" "+ran, "engineering");
		
	}
	@Test
	public void intentionallyfail() {
		Assert.fail();
	}
	
	

}
