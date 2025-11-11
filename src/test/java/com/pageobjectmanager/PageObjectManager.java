package com.pageobjectmanager;

import com.pageobjectmodel.CheckoutPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.PlaceOrderPage;
import com.pageobjectmodel.SearchProductPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	private LoginPage loginPage;
	private FileReaderManager fileReader;
	
	private static PageObjectManager pageObjectManager;
	private static CheckoutPage checkoutPage;
	private static PlaceOrderPage placeOrderPage;
	private static SearchProductPage searchProduct;
	
	public LoginPage getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPage();
			
		}
		return loginPage;
	}
	public FileReaderManager getFileReader() {
		if (fileReader == null) {
			fileReader = new FileReaderManager();
			
		}
		return fileReader;
	}
	public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager == null) {
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}
	
	public static CheckoutPage getCheckoutPage() {
		if (checkoutPage == null) {
			checkoutPage = new CheckoutPage();
		}
		return checkoutPage;
	}
	
	public static PlaceOrderPage getPlaceOrderPage() {
		if (placeOrderPage == null) {
			placeOrderPage = new PlaceOrderPage();
	}
		return placeOrderPage;
	}
	
	public static SearchProductPage getSearchProduct() {
		if (searchProduct == null) {
			searchProduct = new SearchProductPage();
		}
		return searchProduct;
	}
	
	}
	
	


