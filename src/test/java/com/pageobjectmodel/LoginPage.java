package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ExcelUtility;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements {
	@FindBy(id = username_id)
	private WebElement username;
	@FindBy(id = password_id)
	private WebElement password;
	@FindBy(xpath = login_xpath)
	private WebElement login;
	@FindBy(xpath = home_xpath)
	private WebElement expected;

	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	public boolean validLogin(ExtentTest extentTest) throws IOException {

		try {
			staticWait(2000);
			inputPassing(username,
					PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
			inputPassing(password,
					PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
			elementClick(login);
			staticWait(3000);
			validation(expected, ExcelUtility.getCellValue("DATA", "ID", "Title"));
			extentTest.log(Status.PASS, "Login Passed");
		} catch (AssertionError e) {
			extentTest.log(Status.FAIL, "Login Failed" + e.getMessage());
			return false;
		}
		return true;
	}

}
