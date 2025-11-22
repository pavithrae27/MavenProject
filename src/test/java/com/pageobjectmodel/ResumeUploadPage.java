package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.ResumeUploadInterfaceElements;

public class ResumeUploadPage extends Base_Class implements ResumeUploadInterfaceElements {

	@FindBy(xpath = resume_xpath)
	private WebElement resume;

	public ResumeUploadPage() {
		PageFactory.initElements(driver, this);
	}

	public boolean resumeupload(ExtentTest extentTest) {
		try {
			elementClick(resume);
//		public void resumeUploadPage()  {
//			scriptExecutor(resume, null);
//			waitForClickability(resume);
			extentTest.log(Status.PASS, "ITSKills passed");
		} catch (AssertionError e) {
			extentTest.log(Status.FAIL, "ITSkills failed");
			return false;
		}
		return true;

		//
		// StringSelection filePath = new StringSelection
//			
	}

}
