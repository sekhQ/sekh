package com.tfa.vtiger.testscripts;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ExtentReports ext=new ExtentReports();
		ExtentSparkReporter spark = new ExtentSparkReporter("");
		ext.attachReporter(spark);

		ExtentTest extTest =ext.createTest("vt001VerifyLeadCreation");
		extTest.log(Status.PASS, "username is correct" );
		extTest.log(Status.FAIL,"username is correct");
		extTest.log(Status.INFO,"is correct" );
		
		ExtentTest extTest1 =ext.createTest("vt001VerifyLeadCreation");
		extTest1.log(Status.PASS, "xyz is correct" );
		extTest1.log(Status.FAIL,"password is correct");
		extTest1.log(Status.INFO,"is correct" );
		
		
		ext.flush(); 
	}
	

}
