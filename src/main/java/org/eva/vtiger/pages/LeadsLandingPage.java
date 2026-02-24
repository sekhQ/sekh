package org.eva.vtiger.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.tfa.vtiger.utils.WebUtil;

public class LeadsLandingPage {
	
	private WebUtil wu;
	
	public LeadsLandingPage(WebUtil webutil) {
		this.wu=webutil;
		PageFactory.initElements(wu.getDriver(), webutil);
	}
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement clickOn;
	
	
	
	public void clicOnCreateLead() {
		wu.click(clickOn);	
		
	}
	
private void sysou() {
	// TODO Auto-generated method stub

}
	
	
	

}
