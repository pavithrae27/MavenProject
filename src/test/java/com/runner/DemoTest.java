package com.runner;

import java.io.IOException;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import com.utility.FileReaderManager;

public class DemoTest extends Base_Class{
	public static void main(String[] args) throws InterruptedException, IOException {
		
		PageObjectManager.getPageObjectManager().getFileReader();
		launchBrowser(FileReaderManager.getDataProperty("browser"));
		PageObjectManager.getPageObjectManager().getFileReader();
		launchUrl(FileReaderManager.getDataProperty("url"));
		PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
		PageObjectManager.getPageObjectManager();
		PageObjectManager.getSearchProduct().browserProducts();
		PageObjectManager.getPageObjectManager();
		PageObjectManager.getCheckoutPage();
		PageObjectManager.getPageObjectManager();
		PageObjectManager.getPlaceOrderPage();
	
	
		
	}

}
