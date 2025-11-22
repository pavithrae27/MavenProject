package com.runner;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.base.Base_Class;
import com.listener.ExtentReport_Test;
import com.listener.ITestListenerClass;
import com.pageobjectmanager.PageObjectManager;

@Listeners(ITestListenerClass.class)
public class NaukriRunner extends Base_Class {

	@BeforeClass
	public void proprtySetup() {
		browserLaunch(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		launchingUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));

	}

	@Test(priority = 1)
	public void naukriLogin() throws IOException {
		ExtentReport_Test.extenttest = extentReports
				.createTest("Login Test" + " : " + Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(
				PageObjectManager.getPageObjectManager().getNaukriLogin().validLogin(ExtentReport_Test.extenttest));
	}

	@Test(priority = 2)
	public void profileUpdate() throws InterruptedException {
		ExtentReport_Test.extenttest = extentReports
				.createTest("Profile Update Test" + " : "
						+ Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(
				PageObjectManager.getPageObjectManager().profileUpdate().update(ExtentReport_Test.extenttest));
	}

	@Test(priority = 3)
	public void keySkills() {
		ExtentReport_Test.extenttest = extentReports
				.createTest("KeySkills Update Test" + " : "
						+ Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(
				PageObjectManager.getPageObjectManager().getKeyskillspage().keyskills(ExtentReport_Test.extenttest));

	}

	@Test(priority = 4)
	public void employment() throws IOException {

		ExtentReport_Test.extenttest = extentReports
				.createTest("Employment Update Test" + " : "
						+ Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(PageObjectManager.getPageObjectManager().getEmploymentPage()
				.employmentpage(ExtentReport_Test.extenttest));

	}

	@Test(priority = 5)
	public void career() {
		ExtentReport_Test.extenttest = extentReports
				.createTest("Logout Update Test" + " : "
						+ Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(PageObjectManager.getPageObjectManager().getCareerProfilePage()
				.careerprofilepage(ExtentReport_Test.extenttest));

	}

	@Test(priority = 6)
	public void education() {

		ExtentReport_Test.extenttest = extentReports
				.createTest("Education Update Test" + " : "
						+ Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(PageObjectManager.getPageObjectManager().getCareerProfilePage()
				.careerprofilepage(ExtentReport_Test.extenttest));

	}

	@Test(priority = 7)
	public void resumeUpload() {

		ExtentReport_Test.extenttest = extentReports
				.createTest("Resume Update Test" + " : "
						+ Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(PageObjectManager.getPageObjectManager().getCareerProfilePage()
				.careerprofilepage(ExtentReport_Test.extenttest));

	}

	@Test(priority = 8)
	public void logOut() {

		ExtentReport_Test.extenttest = extentReports
				.createTest("Logout Update Test" + " : "
						+ Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(
				PageObjectManager.getPageObjectManager().getLogoutPage().logout(ExtentReport_Test.extenttest));

	}

//		@AfterClass
//		public void termination() {
//			browserTerminate();
//		}
	@BeforeSuite
	private void testStart() {
		extentReportStart(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("reportstart"));
	}

	@AfterSuite
	private void testEnd() throws IOException {
		extentReportTearDown(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("reportend"));
	}

}
