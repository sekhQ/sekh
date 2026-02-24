package org.eva.vtiger.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.tfa.vtiger.utils.WebUtil;

public class Homepage {
	private WebUtil wu;
	public Homepage(WebUtil vt) {
		this.wu=vt;
		
		PageFactory.initElements(wu.getDriver(), this);
	}
	@FindBy(xpath="//a[@href='index.php?module=Leads&action=index']")
	private WebElement ClickOnLeads;
	
	
		public void clickOnLeadsLink() {
			wu.click(ClickOnLeads);
			
		}
	}


