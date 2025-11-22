package com.pageobjectmanager;

import com.pageobjectmodel.CareerProfilePage;
import com.pageobjectmodel.EducationPage;
import com.pageobjectmodel.EmploymentPage;
import com.pageobjectmodel.ITSkillsPage;
import com.pageobjectmodel.KeysSkillsPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.LogoutPage;
import com.pageobjectmodel.ProfileSummaryPage;
import com.pageobjectmodel.ProfileUpdatePage;
import com.pageobjectmodel.ResumeHeadlinePage;
import com.pageobjectmodel.ResumeUploadPage;
import com.utility.FileReaderManager;

public class PageObjectManager {

	private LoginPage loginPage;
	private ProfileUpdatePage profileupdate;
	private ResumeUploadPage resumeUploadPage;
	private ResumeHeadlinePage resumeHeadlinePage;
	private KeysSkillsPage keyskillspage;
	private EmploymentPage employmentPage;
	private EducationPage educationPage;
	private ITSkillsPage itskillsPage;
	private ProfileSummaryPage profileSummaryPage;
	private CareerProfilePage careerProfilePage;
	private LogoutPage logoutPage;
	private FileReaderManager fileReader;
	private static PageObjectManager pageObjectManager;

	public LoginPage getNaukriLogin() {
		if (loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}

	public ProfileUpdatePage profileUpdate() {
		if (profileupdate == null) {
			profileupdate = new ProfileUpdatePage();
		}
		return profileupdate;
	}

	public ResumeUploadPage getResumeUploadPage() {
		if (resumeUploadPage == null) {
			resumeUploadPage = new ResumeUploadPage();
		}

		return resumeUploadPage;
	}

	public ResumeHeadlinePage getResumeHeadlinePage() {
		if (resumeHeadlinePage == null) {
			resumeHeadlinePage = new ResumeHeadlinePage();
		}
		return resumeHeadlinePage;
	}

	public KeysSkillsPage getKeyskillspage() {
		if (keyskillspage == null) {
			keyskillspage = new KeysSkillsPage();
		}
		return keyskillspage;
	}

	public EmploymentPage getEmploymentPage() {
		if (employmentPage == null) {
			employmentPage = new EmploymentPage();
		}
		return employmentPage;
	}

	public EducationPage getEducationPage() {
		if (educationPage == null) {
			educationPage = new EducationPage();
		}
		return educationPage;
	}

	public ITSkillsPage getItskillsPage() {
		if (itskillsPage == null) {
			itskillsPage = new ITSkillsPage();
		}
		return itskillsPage;
	}

	public ProfileSummaryPage getProfileSummaryPage() {
		if (profileSummaryPage == null) {
			profileSummaryPage = new ProfileSummaryPage();
		}
		return profileSummaryPage;
	}

	public CareerProfilePage getCareerProfilePage() {
		if (careerProfilePage == null) {
			careerProfilePage = new CareerProfilePage();
		}
		return careerProfilePage;
	}

	public LogoutPage getLogoutPage() {
		if (logoutPage == null) {
			logoutPage = new LogoutPage();
		}

		return logoutPage;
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

}
