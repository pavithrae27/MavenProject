package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.EmploymentPageInterfaceElements;

public class EmploymentPage extends Base_Class implements EmploymentPageInterfaceElements {

	@FindBy(xpath = employment_xpath)
	private WebElement employment;
	@FindBy(xpath = currentemp_xpath)
	private WebElement current_employment_details;
	@FindBy(xpath = emp_type_Xpath)
	private WebElement employmenttype;
	@FindBy(xpath = exp_yrs_xpath)
	private WebElement expyears;
	@FindBy(xpath = exp_months_xpath)
	private WebElement expmonths;
	@FindBy(id = comp_name_id)
	private WebElement comp_name;
	@FindBy(name = title_name)
	private WebElement jobtitle;
	@FindBy(id = joindate_id)
	private WebElement joiningdate;
	@FindBy(id = joinmonth_id)
	private WebElement joiningmonth;
	@FindBy(xpath = currentctc_xpath)
	private WebElement current_ctc;
	@FindBy(xpath = skillused_xpath)
	private WebElement skillused;
	@FindBy(id = jobprofile_id)
	private WebElement jobprofile;
	@FindBy(id = noticeperiod_id)
	private WebElement noticeperiod;
	@FindBy(id = saveemp_id)
	private WebElement save;

	public EmploymentPage() {
		PageFactory.initElements(driver, this);
	}

	public boolean employmentpage(ExtentTest extentTest) throws IOException {
		try {
			elementClick(employment);
			elementClick(current_employment_details);
			elementClick(employmenttype);
			implicitWait(exp_yrs_xpath, 2);
			elementClick(expyears);
			elementClick(expmonths);
			inputPassing(comp_name, "ABC");
			inputPassing(jobtitle, "Quality Analyst");
			inputPassing(jobprofile, "jobprofile");
			elementClick(joiningdate);
			elementClick(joiningmonth);
			inputPassing(current_ctc, "current_ctchdone");
			inputPassing(skillused, "skillused");
			inputPassing(jobprofile, "jobprofile");
			elementClick(noticeperiod);
			elementClick(save);
			extentTest.log(Status.PASS, "employment passed");
		} catch (AssertionError e) {
			extentTest.log(Status.FAIL, "employment failed");
			return false;
		}
		return true;
	}

}
