package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.CareerProfileInterfaceElements;

public class CareerProfilePage extends Base_Class implements CareerProfileInterfaceElements {
	@FindBy(xpath = currentind_xpath)
	private WebElement currentindustry;
	@FindBy(xpath = dept_xpath)
	private WebElement department;
	@FindBy(xpath = desiredjob_xpath)
	private WebElement desiredjob;
	@FindBy(xpath = emptype_xpath)
	private WebElement employmenttype;
	@FindBy(xpath = preferrefshift_xpath)
	private WebElement preferrefshit;
	@FindBy(xpath = preflocation_xpath)
	private WebElement preferredlocation;
	@FindBy(xpath = expsalary_xpath)
	private WebElement expectedsalary;

	public CareerProfilePage() {
		PageFactory.initElements(driver, this);
	}

	public boolean careerprofilepage(ExtentTest extentTest) {
		try {
			inputPassing(currentindustry, "Infosys");
			inputPassing(department, "Quality Analyst");
			elementClick(desiredjob);
			elementClick(employmenttype);
			elementClick(preferrefshit);
			inputPassing(preferredlocation, " chennai");
			inputPassing(expectedsalary, "1000000");
			extentTest.log(Status.PASS, "ITSKills passed");
		} catch (AssertionError e) {
			extentTest.log(Status.FAIL, "ITSkills failed");
			return false;
		}
		return true;
	}
	//

}
