package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.LogoutInterfaceElements;

public class LogoutPage extends Base_Class implements LogoutInterfaceElements {

	@FindBy(xpath = options_xpath)
	private WebElement options;
	@FindBy(xpath = logout_xpath)
	private WebElement logout;

	public LogoutPage() {
		PageFactory.initElements(driver, this);
	}

	public boolean logout(ExtentTest extentTest) {

		try {
			elementClick(options);
			elementClick(logout);
			extentTest.log(Status.PASS, "ITSKills passed");
		} catch (AssertionError e) {
			extentTest.log(Status.FAIL, "ITSkills failed");
			return false;
		}
		return true;
	}

}
