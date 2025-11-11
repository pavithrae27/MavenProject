package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelement.SearchProductInterfaceElements;

public class SearchProductPage extends Base_Class implements SearchProductInterfaceElements{
	
	@FindBy(xpath = laptop_xpath)
	private WebElement laptop;
	
	@FindBy(xpath = model_xpath)
	private WebElement model;
	
	@FindBy(xpath = addtocart_xpath)
	private WebElement addtocart;
	
	public SearchProductPage() {
		PageFactory.initElements(driver,this);
	}
	
	public void browserProducts() throws IOException, InterruptedException {
		clickOnElement(laptop);
		Thread.sleep(2000);
		clickOnElement(model);
		Thread.sleep(2000);
		clickOnElement(addtocart);
		Thread.sleep(2000);
		handleAlerts("ok");
		
	}

	

}
