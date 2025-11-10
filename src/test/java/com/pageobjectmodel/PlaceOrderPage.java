package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelement.PlaceOrderPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;
import com.utility.FileReaderManager;

public class PlaceOrderPage extends Base_Class implements PlaceOrderPageInterfaceElements {
	
	@FindBy(xpath = name_xpath)
	private WebElement name;
	
	@FindBy(xpath= country_xpath)
	private WebElement country;
	
	
	@FindBy(xpath = city_xpath)
	private WebElement city;
	
	@FindBy(xpath= creditcard_xpath)
	private WebElement creditcard;
	
	@FindBy(xpath = month_xpath)
	private WebElement month;
	
	@FindBy(xpath= year_xpath)
	private WebElement year;
	
	@FindBy(xpath = purchace_xpath)
	private WebElement purchace;
	
	@FindBy(xpath= thankyou_xpath)
	private WebElement thankyou;
	
	@FindBy(xpath = ordermsg_xpath)
	private WebElement ordermsg;
	
	@FindBy(xpath= ok_xpath)
	private WebElement okbutton;
	
	@FindBy(xpath= logout_xpath)
	private WebElement logout;
	
	public PlaceOrderPage() {
		PageFactory.initElements(driver, this);
		
		
	}
	
	public void placeOrder() {
		implicitwait(2);
		PageObjectManager.getPageObjectManager().getFileReader();
		passInput(name,FileReaderManager.getDataProperty("name"));
		PageObjectManager.getPageObjectManager().getFileReader();
		passInput(country,FileReaderManager.getDataProperty("country"));
		PageObjectManager.getPageObjectManager().getFileReader();
		passInput(city,FileReaderManager.getDataProperty("city"));
		PageObjectManager.getPageObjectManager().getFileReader();
		passInput(creditcard,FileReaderManager.getDataProperty("creditcard"));
		PageObjectManager.getPageObjectManager().getFileReader();
		passInput(month,FileReaderManager.getDataProperty("month"));
		PageObjectManager.getPageObjectManager().getFileReader();
		passInput(year,FileReaderManager.getDataProperty("year"));
		clickOnElement(purchace);
		dynamicScreenShot("orderplaced");
		System.out.println(getText(thankyou));
		System.out.println(getText(ordermsg));
		clickOnElement(okbutton);
		dynamicScreenShot("homepageafterorderplaced");
		clickOnElement(logout);
		
		
		
	}

}
