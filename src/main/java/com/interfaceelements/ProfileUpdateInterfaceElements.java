package com.interfaceelements;

public interface ProfileUpdateInterfaceElements {

	String menu_linkText = "Complete profile";
	
	String viewProfile_linkText = "View & Update Profile";
	
	String edit_xpath = "//em[@class='icon edit ']";
	
	String workStatus_xpath = "(//label[@class='radio-lbl'])[2]";
	
	String year_xpath = "//input[@placeholder='Select year']";
	
	String selYear_css = "a[data-id='exp-years-droope_2']";
	
	String month_xpath = "//input[@placeholder='Select month']";
	
	String month1_css = "a[data-id='exp-months-droope_1']";
	
	String currSalary_xpath = "//input[@class='currency-input ']";
	
	String salaryBreakdown_id = "salaryBreakDownDDFor";
	
	String salaryFix_css = "a[data-id='salaryBreakDownDD_1']";

	String currLocation_css = "[for='location-country-india']";
	
	String selLoc_id = "locationSugg";
	
	String chennai_xpath = "//li[text()='Chennai']";
	
	String save_xpath = "(//button[@class='btn-dark-ot'])[3]";
	
	String cancel_linkText = "Cancel";

}
