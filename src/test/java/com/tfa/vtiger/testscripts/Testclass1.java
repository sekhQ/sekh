package com.tfa.vtiger.testscripts;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Testclass1 {

	@BeforeMethod
	public void beforetest1() {
		System.out.println("beforetest");
	}
	@AfterMethod
	public void aftermethod() {
		System.out.println("aftermethod");
	}
	
	
	@BeforeClass
	public void beforeclass() {
		System.out.println("beforeclass");
	}
	@AfterClass
	public void afterclass() {
	System.out.println("afterclass");	
	}
	
	
	
	@BeforeMethod
	public void beforemethod(){
		System.err.println("beforemethod");
	}
	
	@AfterMethod
	public void aftermethd() {
		System.err.println("asftermethd");
	}
	
	@Test
	void tc1() {
		System.out.println("tc1");
	}
	
	@Test
	void tc2() {
		System.out.println("tc2");
		
	}@Test
	void tc3() {
		System.out.println("tc3");	
	}
	
@Test
void tc4() {
	System.out.println("tc4");	
}


}
