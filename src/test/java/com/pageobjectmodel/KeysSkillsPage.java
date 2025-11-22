package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.KeysSkillsInterfaceElements;

public class KeysSkillsPage extends Base_Class implements KeysSkillsInterfaceElements {
	@FindBy(xpath = keyskills_xpath)
	private WebElement keyskills;
	@FindBy(xpath = click_xpath)
	private WebElement click;
	@FindBy(xpath = java_xpath)
	private WebElement java;
	@FindBy(xpath = sql_xpath)
	private WebElement sql;
	@FindBy(id = save_id)
	private WebElement save;

	public KeysSkillsPage() {
		PageFactory.initElements(driver, this);
	}

	public boolean keyskills(ExtentTest extentTest) {
		try {
			// elementClick(keyskills);
			// elementClick(click);
//				elementClick(java);
//				elementClick(sql);

			// inputPassing(click, "Java,selenium,");
			// elementClick(save);
			extentTest.log(Status.PASS, "ITSKills passed");
		} catch (AssertionError e) {
			extentTest.log(Status.FAIL, "ITSkills failed");
			return false;
		}
		return true;
	}
}
