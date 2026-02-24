   package com.tfa.vtiger.testscripts;

import org.eva.vtiger.pages.CreateLaedPage;
import org.eva.vtiger.pages.Homepage;
import org.eva.vtiger.pages.LeadsLandingPage;
import org.eva.vtiger.pages.LoginPage;
import org.tfa.vtiger.utils.WebUtil;

public class VerifyLeadsTestScripts {


	public void vt001VerifyLeadCreation() {
		
		WebUtil wu = new WebUtil();
		 wu.launchBrowser();
		wu.openURL("http://localhost:8888/");  
	      // wu.validateTitleContains("vtuger CRM 5 commercial open source CRM", "login Page");
		LoginPage lg = new LoginPage(wu);
		lg.eterusername( "admin");
		lg.eteruserpassword("admin");
		lg.clickOnSubmitButton();
		Homepage hp = new Homepage(wu); 
		hp.clickOnLeadsLink();
		LeadsLandingPage	llp=new  LeadsLandingPage(wu);	
		llp.clicOnCreateLead();
		 
		 CreateLaedPage createleadpage = new  CreateLaedPage(wu);
		createleadpage.enterfirstname("qasim");
		createleadpage.enterlastname("sekh");
	    createleadpage.companypage("it company");
		createleadpage.title("teem");
		createleadpage.Annual("20");
		createleadpage.NoofEmployee("500");
		createleadpage.Gmail("bhaiqasim@gmail.com");
		createleadpage.Textarea("This is line is good ");
		createleadpage.code("2006");
		createleadpage.country("india");
		createleadpage.Lead("agency");
		createleadpage.phone("9794850264");
		createleadpage.Mobile("9118414172");
		createleadpage.Fax("Max");
		createleadpage.secondgmail("qasimsekh@gmail.com");
		createleadpage.website("google");
		createleadpage.leadstatus("complete");
		createleadpage.rating("activate");
		createleadpage.pobox("openbox");
		createleadpage.city("Bhadohi");
		createleadpage.state("UP");
		createleadpage.description("All form is compalate ");
		createleadpage.clickOnsave(null);
		
		//createleadpage.companyname("");
//		wu.sendKeys("//input[@name='user_name']", "admin");
//		wu.sendKeys("//input[@name='user_password']", "admin");
//		wu.click("//input[@id='submitButton']");
//	    wu.click("//a[text()='Leads']");
//	    wu.click("//img[@title=\"Create Lead...\"]");
//	    wu.selectFromDropdownByText("//select[@name='salutationtype']", "Mr.");
//	    wu.sendKeys("//input[@name='firstname']", "qasim");
//        wu.sendKeys("//input[@name='lastname']", "sekh"); 
//        wu.sendKeys("//input[@name='company']", "It companay");
//        wu.sendKeys("//input[@name='designation']", "indastirise");
//        wu.selectFromDropdownByText("//select[@name=\"leadsource\"]", "Employee");
//   	   wu.selectFromDropdownByText("//select[@name='industry']", "Engineering");
//   	   wu.sendKeys("//input[@name='annualrevenue']", "20");
//   	   wu.sendKeys("//input[@id='noofemployees']", "200");
//   	   wu.sendKeys("//input[@id='secondaryemail']", "bhaiqsim@gmail.com");
//   	   wu.sendKeys("//textarea[@name=\"lane\"]", "this line is good");
//   	   wu.sendKeys("//input[@name='code']", "3005");
//   	   wu.sendKeys("//input[@name='country']", "indian");
//   	   wu.sendKeys("//input[@name='lead_no']", "agency");
//   	   wu.sendKeys("//input[@id='phone']", "+91 9794850264");
//   	   wu.sendKeys("//input[@name='mobile']", "9794850264");
//   	   wu.sendKeys("//input[@name='fax']", "max");
//   	   wu.sendKeys("//input[@name='email']", "qasimsekh6@gmail.com");
//   	   wu.sendKeys("//input[@name='website']", "google");
////   	   wu.selectFromDropdownByText("//select[@name='leadstatus']", "cold");
////   	   wu.selectFromDropdownByText("//select[@name='rating']", "active");
//   	   wu.sendKeys("//input[@name='pobox']", "openbox");
//   	   wu.sendKeys("//input[@name='city']", "Bhadohi");
//   	   wu.sendKeys("//input[@name='state']", "uttarprades");
//   	   wu.sendKeys("//textarea[@name='description']", "life is good");
//   	   wu.click("//input[@class=\"crmButton small save\"]");
//   	   wu.click("//input[@name='button_First Name']");
//   	   
//   	   
//   	   
    	   
	}


	public void vt002VerifyDeleteLead() {
    WebUtil wu1 =new WebUtil();
    
    
    
	}




}
