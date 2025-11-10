package com.interfaceelement;

public interface PlaceOrderPageInterfaceElements {
	
	String name_xpath ="//input[@id='name']";
	
	String country_xpath ="//input[@id='country']";
	
	String city_xpath ="//input[@id='city']";
	
	String creditcard_xpath ="//input[@id='card']";
	
	String month_xpath ="//input[@id='month']";
	
	String year_xpath ="//input[@id='year']";
	
	String purchace_xpath ="//button[text()='Purchase']";
	
	String thankyou_xpath ="//h2[text()='Thank you for your purchase!']";
	
	String ordermsg_xpath ="//div[@data-timer='null']";
	
	String ok_xpath ="//button[text()='OK']";
	
	String logout_xpath ="//a[text()='Log out']";
	
	

}
