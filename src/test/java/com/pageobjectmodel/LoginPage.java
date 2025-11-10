package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelement.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;
import com.utility.FileReaderManager;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements{
	
	@FindBy(id = login_id)
	private WebElement login;
	
	@FindBy(css = username_css)
	private WebElement username;
	
	@FindBy(xpath = password_xpath)
	private WebElement password;
	
	@FindBy(xpath = signin_xpath)
	private WebElement sigin;
	
	@FindBy(id = title_id)
	private WebElement title;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
		
	}
	public void validLogin() throws InterruptedException {
		clickOnElement(login);
		Thread.sleep(3000);
		PageObjectManager.getPageObjectManager().getFileReader();
		Thread.sleep(2000);
		passInput(username, FileReaderManager.getDataProperty("username"));
		
		Thread.sleep(3000);
		PageObjectManager.getPageObjectManager().getFileReader();
		Thread.sleep(3000);
		passInput(password, FileReaderManager.getDataProperty("password"));
        clickOnElement(sigin);
        Thread.sleep(2000);
        getText(title);
	}
	
	
	

}
