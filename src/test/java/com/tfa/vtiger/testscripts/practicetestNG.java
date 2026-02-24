package com.tfa.vtiger.testscripts;

import org.testng.annotations.Test;

public class practicetestNG {
    //    @Test(priority = 1) will be start 1 without priority will be run alphabetical
   //	@Test(invocationCount=5)
//	@Test(enabled=false)
	
	@Test(priority=1)
	public void browserlaunch() {
		
		System.out.println("browser launch");
	}
	@Test (priority=2)
	public void openurl() {
		System.out.println("application open");
	}
	@Test(priority=3)
	public void browserclose() {
		System.out.println("browser close");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//annotions @Test
//	@BeforeMethod
//	@AfterMethod
//	@BeforeClass
//	@AfterClass
//	@Beforesuite
//	@Aftersuite
	//dataprovider(data provider)
	//priorty
	//enabled
	//listeners
	//dependsonmethod
	//dependsgroup
	//innvoction
	//testng.xml
	//parameter

}
