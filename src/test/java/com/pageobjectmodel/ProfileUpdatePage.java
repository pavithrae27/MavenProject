package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.ProfileUpdateInterfaceElements;

public class ProfileUpdatePage extends Base_Class implements ProfileUpdateInterfaceElements {

	@FindBy(linkText = menu_linkText)
	private WebElement menu;
	@FindBy(linkText = viewProfile_linkText)
	private WebElement viewProfile;
	@FindBy(xpath = edit_xpath)
	private WebElement edit;
	@FindBy(xpath = workStatus_xpath)
	private WebElement workStatus;
	@FindBy(xpath = year_xpath)
	private WebElement year;
	@FindBy(css = selYear_css)
	private WebElement selYear;
	@FindBy(xpath = month_xpath)
	private WebElement month;
	@FindBy(css = month1_css)
	private WebElement month1;
	@FindBy(xpath = currSalary_xpath)
	private WebElement currsalary;
	@FindBy(id = salaryBreakdown_id)
	private WebElement salaryBreakdown;
	@FindBy(css = salaryFix_css)
	private WebElement salaryFix;

	@FindBy(css = currLocation_css)
	private WebElement location;

	@FindBy(id = selLoc_id)
	private WebElement loc;
	@FindBy(xpath = chennai_xpath)
	private WebElement chennai;
	@FindBy(xpath = save_xpath)
	private WebElement save;

	public void ProfileUpdate() {
		PageFactory.initElements(driver, this);
	}

	public boolean update(ExtentTest extentTest) throws InterruptedException {
		try {
			implicitWait(menu_linkText, 5);
			elementClick(menu);
//				elementClick(viewProfile);
			// implicitWait(edit_xpath, 2);
			elementClick(edit);
			implicitWait(workStatus_xpath, 2);
			elementClick(workStatus);

			staticWait(2000);
			elementClick(year);
			implicitWait(selYear_css, 2);
			elementClick(selYear);
			elementClick(month);
			elementClick(month1);
			// implicitWait(currSalary_xpath, 2);
			staticWait(7000);
			elementClick(currsalary);

			inputPassing(currsalary, "400000");
			implicitWait(salaryBreakdown_id, 2);
			elementClick(salaryBreakdown);
			elementClick(salaryFix);
			implicitWait(currLocation_css, 2);
			elementClick(location);
			implicitWait(selLoc_id, 2);
			elementClick(loc);
			staticWait(7000);
			elementClick(chennai);
			implicitWait(save_xpath, 2);
			elementClick(save);

			extentTest.log(Status.PASS, "Profile Update Passed");
		} catch (AssertionError e) {
			extentTest.log(Status.FAIL, "Profile Update Failed" + e.getMessage());
			return false;
		}
		return true;

	}

}
