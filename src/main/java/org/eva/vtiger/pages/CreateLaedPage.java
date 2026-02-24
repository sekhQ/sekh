package org.eva.vtiger.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.tfa.vtiger.utils.WebUtil;

public class CreateLaedPage {
	private  WebUtil wu;
	
	public CreateLaedPage(WebUtil webutil) {
		this.wu=webutil;
		PageFactory.initElements(wu.getDriver(), this);
	}
//	locator
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstnameval;
	
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastname;
	
	@FindBy(xpath="//input[@name='company']")
	private WebElement companypage;
	
	@FindBy(xpath="//input[@name='designation']")
	private WebElement title;
	
	@FindBy(xpath="//input[@name='annualrevenue']")
	private WebElement Annual;
	
	@FindBy(xpath="//input[@id='noofemployees']")
	private WebElement NoofEmployee;
	
	@FindBy(xpath="//input[@id='secondaryemail']")
	private WebElement Gmail;
	
	@FindBy(xpath="//textarea[@name='lane']")
	private WebElement Textarea;
	
	@FindBy(xpath="//input[@name='code']")
	private WebElement code;
	
	@FindBy(xpath="//input[@name='country']")
	private WebElement country;
	
	@FindBy(xpath="//input[@name='lead_no']")
	private WebElement Lead;
	
	@FindBy(xpath="//input[@id='phone']")
	private WebElement Phone;
	
	@FindBy(xpath="//input[@name='mobile']")
	private WebElement MobileNumber;
	
	@FindBy(xpath="//input[@name='fax']")
	private WebElement Fax;
	
	@FindBy(xpath="//input[@name='email']")
	private WebElement Email;
	
	@FindBy(xpath="//input[@name='website']")
	private WebElement website;
	
	@FindBy(xpath="//select[@name='leadstatus']")
	private WebElement Leads;
	
	@FindBy(xpath="//select[@name='rating']")
	private WebElement Rating;
	
	@FindBy(xpath="//input[@name='pobox']")
	private WebElement Box;
	
	@FindBy(xpath="//input[@name='city']")
	private WebElement city;
	
	@FindBy(xpath="//input[@name='state']")
	private WebElement state;
	
	@FindBy(xpath="//textarea[@name='description']")
	private WebElement Description;
	
	@FindBy(xpath="//input[@class=\'crmbutton small save\']")
	private WebElement save;
	//please create a constructor and pass webutil object
	public void enterfirstname(String firstnameva) {
		wu.sendKeys(firstnameval,firstnameva);
	}
 public void enterlastname(String lastname1) {
	 wu.sendKeys(lastname,lastname1);
 }
 
 public void companypage(String value1) {
	 wu.sendKeys(companypage, value1);
 }
 
 public void title(String value) {
	 wu.sendKeys(title, value);
 }
 public void Annual(String value) {
	 wu.sendKeys(Annual, value);
	 
 }
 public void NoofEmployee(String value) {
	 wu.sendKeys(NoofEmployee, value);
 }
 public void Gmail(String value) {
	 wu.sendKeys(Gmail, value); 
 }
 
public void Textarea(String value) {
	wu.sendKeys(Textarea, value);
}
public void code(String value) {
	wu.sendKeys(code, value);
}
public void country(String value) {
	wu.sendKeys(country, value);
}

public void Lead(String value) {
	wu.sendKeys(Lead, value);
	
}
 public void phone(String value) {
	 wu.sendKeys(Phone, value);
 }
 public void Mobile(String value) {
	 wu.sendKeys(MobileNumber, value);
 }
 public void Fax(String value) {
	 wu.sendKeys(Fax, value);
 }
 public void secondgmail (String value ) {
	 wu.sendKeys(Email, value);
 }
 public void website(String value) {
	 wu.sendKeys(website, value);
 }
 public void leadstatus (String value) {
	 wu.sendKeys(Leads, value);
 }
 public void rating(String value) {
	 wu.sendKeys(Rating, value);
 }
 public void pobox(String value) {
	 wu.sendKeys(Box, value);
 }
 public void city(String value) {
	 wu.sendKeys(city, value);
 }
 public void state (String value) {
	 wu.sendKeys(state, value);
 }
 public void description (String value ) {
	 wu.sendKeys(Description, value);
 }
 public void clickOnsave(String value) {
	 wu.click(save);
 }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
}
