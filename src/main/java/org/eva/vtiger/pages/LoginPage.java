package org.eva.vtiger.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.tfa.vtiger.utils.WebUtil;

public class LoginPage {
	
	private WebUtil wu;
	
	public LoginPage(WebUtil vt) {
		this.wu=vt;
		PageFactory.initElements(wu.getDriver(), this);
		
	}
	//locator
	@FindBy(xpath="//input[@name='user_name']")
	private WebElement username;

		
	@FindBy(xpath="//input[@name='user_password']")
	private WebElement userpassword;
	
	@FindBy(xpath="//input[@id='submitButton']")
	private WebElement loginbutton;
	
	//method
	
	public void eterusername( String value) {
		wu.sendKeys(username,value);
	}
	
	public void eteruserpassword(String value) {
		wu.sendKeys(userpassword,value);
	}
	
	public void clickOnSubmitButton() {
		wu.click(loginbutton); 
	}
	

}
