package com.tfa.vtiger.testscripts;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.tfa.vtiger.utils.WebUtil;

public class Vtigerautomation {
	
	@BeforeClass
		public void beformethod() {
		System.out.println("is");
	}
	public void openBrowser() {
		 WebUtil wu=new WebUtil();
		wu.launchBrowser();
		wu.openURL("http://localhost:8888/");
		
	}
	
	@AfterClass
	public void quitBrowser() {
		 WebUtil wu=new WebUtil();
		wu.closeCurrentWindow();
	}
	@BeforeMethod
	public void login() {
//		wu.openURL("http://localhost:8888/");
//		wu.sendKeys("//input[@name='user_name']", "admin");
//		wu.sendKeys("//input[@name='user_password']", "admin");
//		wu.click(" ");
	}

}
