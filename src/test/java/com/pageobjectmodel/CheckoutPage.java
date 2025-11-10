package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelement.CheckOutPageInterfaceElements;

public class CheckoutPage extends Base_Class implements CheckOutPageInterfaceElements {
	
	@FindBy(linkText = cart_xpath)
	private WebElement cart;
	
	@FindBy(name = placeorder_xpath)
	private WebElement placeorder;
	
	@FindBy(xpath = ordername_xpath)
	private WebElement ordername;
	
	public CheckoutPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	public void loadCheckOutPage() {
		implicitwait(5);
		clickOnElement(cart);
		explicitWait(ordername, 20);
		dynamicScreenShot("cartpage");
		clickOnElement(placeorder);
		
		
		
	}
	
	
	
	

}
