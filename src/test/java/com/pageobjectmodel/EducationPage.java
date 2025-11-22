package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.EducationInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class EducationPage extends Base_Class implements EducationInterfaceElements {

	@FindBy(xpath = edu_xpath)
	private WebElement education;
	@FindBy(xpath = deg_xpath)
	private WebElement degree;
	@FindBy(id = univ_id)
	private WebElement university;
	@FindBy(id = spec_id)
	private WebElement specialization;
	@FindBy(id = type_id)
	private WebElement coursetype;
	@FindBy(xpath = start_xpath)
	private WebElement startingdate;
	@FindBy(xpath = end_xpath)
	private WebElement enddate;
	@FindBy(xpath = grade_xpath)
	private WebElement grade;
	@FindBy(id = mark_id)
	private WebElement mark;
	@FindBy(id = saveedu_id)
	private WebElement saveeducation;

	public EducationPage() {
		PageFactory.initElements(driver, this);
	}

	public boolean educationpage(ExtentTest extentTest) {
		try {
			elementClick(education);
			elementClick(degree);
			inputPassing(university,
					PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("Lovely university"));
			inputPassing(specialization,
					PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("BE-ECE"));
			elementClick(coursetype);
			inputPassing(startingdate,
					PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("20/07/2020"));
			inputPassing(enddate, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("enddate"));
			elementClick(grade);
			elementClick(mark);
			elementClick(saveeducation);
			extentTest.log(Status.PASS, "login passed");

		} catch (Exception e) {
			extentTest.log(Status.FAIL, "login failed");
			return false;
		}
		return true;
	}

}
