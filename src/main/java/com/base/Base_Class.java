package com.base;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public abstract class Base_Class {

	public static WebDriver driver;
	public static ExtentReports extentReports;
	public static File file;
	private static JavascriptExecutor javaScriptExecutor;

	// Browser Launch
	protected static void browserLaunch(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				System.getProperty("webdriver.edge.driver", "C:\\Users\\karthiga\\OneDrive\\Desktop\\edge");
				@SuppressWarnings("unused")
				WebDriver driver = new EdgeDriver();
				driver = new EdgeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else if (browserName.equalsIgnoreCase("safari")) {
				driver = new SafariDriver();
			}
			driver.manage().window().maximize();
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the browser launch");
		}

	}

	// Launching Url
	protected static void launchingUrl(String url) {
		try {
			driver.get(url);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the url launch");
		}
	}

	// Input Passing
	protected static void inputPassing(WebElement element, String value) {
		try {
			element.sendKeys(value);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the value pass");
		}
	}

	// Element click
	protected static void elementClick(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the element click");
		}
	}

	// Navigate Methods
	protected static void navigateMethods(String type) {
		try {
			if (type.equalsIgnoreCase("back")) {
				driver.navigate().back();
			} else if (type.equalsIgnoreCase("refresh")) {
				driver.navigate().refresh();
			} else if (type.equalsIgnoreCase("forward")) {
				driver.navigate().forward();
			}
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the navigation method");
		}
	}

	// Navigate to Url
	protected static void navigateToUrl(String navigateUrl) {
		try {
			driver.navigate().to(navigateUrl);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the navigate to another url");
		}
	}

	// Static Wait
	protected static void staticWait(int milliSec) {
		try {
			Thread.sleep(milliSec);
		} catch (InterruptedException e) {
			Assert.fail("ERROR:Occurs during static wait");
		}
	}

	// Implicit Wait
	protected static void implicitWait(String type, int duration) {
		if (type.equalsIgnoreCase("seconds")) {

		} else if (type.equalsIgnoreCase("minutes"))
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(duration));
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(duration));
	}

	// Select Dropdown
	protected static void selectDropdown(WebElement element, String type, String value) {
		try {
			Select select = new Select(element);
			if (type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
			} else if (type.equalsIgnoreCase("value")) {
				select.selectByValue(value);
			} else if (type.equalsIgnoreCase("visibleText")) {
				select.selectByVisibleText(value);
			}
		} catch (NumberFormatException e) {
			Assert.fail("ERROR:Occurs during the dropdown select");
		}
	}

	// Deselect Dropdown
	protected static void deselectDropdown(WebElement element, String type, String value) {
		try {
			Select select = new Select(element);
			if (type.equalsIgnoreCase("index")) {
				select.deselectByIndex(Integer.parseInt(value));
			} else if (type.equalsIgnoreCase("value")) {
				select.deselectByValue(value);
			} else if (type.equalsIgnoreCase("visibleText")) {
				select.deselectByVisibleText(value);
			}
		} catch (NumberFormatException e) {
			Assert.fail("ERROR:Occurs during the dropdown deselect");
		}
	}

	// Deselect All
	protected static void deselectAll(WebElement element) {
		try {
			Select select = new Select(element);
			select.deselectAll();
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the deselect all method");
		}
	}

	// Browser Close
	protected static void browserClose() {
		try {
			driver.close();
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the close method");
		}
	}

	// Browser Terminate or Quit
	protected static void browserTerminate() {
		try {
			driver.quit();
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the termination of the browser");
		}
	}

	// Is Multiple
	protected static void isMultiple(WebElement element) {
		try {
			Select select = new Select(element);
			boolean multiple = select.isMultiple();
			System.out.println("The dropdown is multiple " + multiple);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the dropdown is multiple or not");
		}
	}

	// Get Option
	protected static void getOption(WebElement element) {
		try {
			Select select = new Select(element);
			List<WebElement> options = select.getOptions();
			System.out.println(options);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the get option method");
		}
	}

	// Get All Options
	protected static void getAllOptions(WebElement element) {
		try {
			Select select = new Select(element);
			List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
			System.out.println(allSelectedOptions);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the get all option method");
		}
	}

	// Get First Selected Option
	protected static void getFirstSelectedOpt(WebElement element) {
		try {
			Select select = new Select(element);
			WebElement firstSelectedOption = select.getFirstSelectedOption();
			System.out.println(firstSelectedOption);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the get first selected option method");
		}
	}

	// Is Enable
	protected static void elementIsEnable(WebElement element) {
		try {
			boolean enabled = element.isEnabled();
			System.out.println("The element is enabled " + enabled);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the element is enabled");
		}
	}

	// Is Displayed
	protected static void elementIsDisplayed(WebElement element) {
		try {
			boolean enabled = element.isDisplayed();
			System.out.println("The element is displayed " + enabled);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the element is displayed");
		}
	}

	// Is Selected
	protected static void elementIsSelected(WebElement element) {
		try {
			boolean enabled = element.isSelected();
			System.out.println("The element is selected " + enabled);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the element is selected");
		}
	}

	// Get Title
	protected static void getTitle() {
		try {
			driver.getTitle();
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the get title method");
		}
	}

	// Get Text
	protected static void getText(WebElement element) {
		try {
			String text = element.getText();
			System.out.println(text);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the get text method");
		}
	}

	// Getting the current url
	protected static void getCurrentUrl() {
		try {
			String currentUrl = driver.getCurrentUrl();
			System.out.println(currentUrl);
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the get current url method");
		}
	}

	// Get Attribute
	protected static void getAttribute(WebElement element, String value) {
		String attribute = element.getAttribute("value");
		System.out.println(attribute);
	}

	// Screenshot
	protected static void takesScreenshot(String location, String fileformat) {
		try {
			Date currentDate = new Date();
			String dateFile = currentDate.toString().replace(" ", "_").replace(":", "_");
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(screenshot, new File(location + dateFile + fileformat));
		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during Screenshot");
		}
	}

	// Frame
	protected static void frames(WebElement element, String type, String value) {
		try {
			if (type.equalsIgnoreCase("index")) {
				driver.switchTo().frame(Integer.parseInt(value));
			} else if (type.equalsIgnoreCase("name")) {
				driver.switchTo().frame(value);
			} else if (type.equalsIgnoreCase("element")) {
				driver.switchTo().frame(element);
			}

		} catch (NumberFormatException e) {
			Assert.fail("ERROR:Occurs during the frame method");
		}
	}

	// Parent Frame
	protected static void frames(String type) {
		try {
			if (type.equalsIgnoreCase("parent")) {
				driver.switchTo().parentFrame();
			} else if (type.equalsIgnoreCase("default")) {
				driver.switchTo().defaultContent();
			}

		} catch (Exception e) {
			Assert.fail("ERROR:Occurs during the frame method");
		}
	}

	public static void extentReportStart(String location) {
		extentReports = new ExtentReports();
		file = new File(location);
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
		extentReports.attachReporter(sparkReporter);
		extentReports.setSystemInfo("OS", System.getProperty("os.name"));
		extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
	}

	public static void extentReportTearDown(String location) throws IOException {
		extentReports.flush();
		file = new File(location);
		Desktop.getDesktop().browse((file).toURI());
	}

	public String takesScreenshot() throws IOException {
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		String timeStamp = new SimpleDateFormat("УУУуМ_HHmmss").format(new Date());
		File scrfile = screenshot.getScreenshotAs(OutputType.FILE);
		File destfile = new File("Screenshort\\-png" + "_" + timeStamp + "•png");
		FileHandler.copy(scrfile, destfile);
		return destfile.getAbsolutePath();
	}

	protected static void validation(WebElement element, String expected) {
		try {
			Assert.assertEquals(element.getText(), expected);
			System.out.println(element.getText());
		} catch (Exception e) {
			Assert.fail("Error occurs during validation");
		}
	}

	public static void scriptExecutor(String value, WebElement element) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			if (value.equalsIgnoreCase("element Name")) {
				js.executeScript("arguments[0].scrollIntoView();", element);
			} else if (value.equalsIgnoreCase("scroll down")) {
				js.executeScript("arguments[0].scrollBy(0,range);");
			} else if (value.equalsIgnoreCase("scroll up")) {
				js.executeScript("arguments[0].scrollBy(0,range);");
			} else if (value.equalsIgnoreCase("click")) {
				js.executeScript("arguments[0].click();", element);
			} else if (value.equalsIgnoreCase("send keys")) {
				js.executeScript("arguments[0].value='someValue';", element);
			} else if (value.equalsIgnoreCase("scroll down")) {
				js.executeScript("arguments[0].scrollBy(0,range);");
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING SCRIPT EXECUTOR");
		}
	}

	public static void javaScriptSendkeys(WebElement element, String value) {
		try {

			javaScriptExecutor = (JavascriptExecutor) driver;
			javaScriptExecutor.executeScript("arguments[0].value=arguments[1];", element, value);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING JAVASCRIPT SENDKEYS");
		}

	}

	public static void javaScriptClick(WebElement element) {
		try {
			javaScriptExecutor = (JavascriptExecutor) driver;
			javaScriptExecutor.executeScript("arguments[0].click();", element);
		} catch (Exception e) {

			Assert.fail("ERROR : OCCURED DURING JAVA SCRIPT CLICK");
		}
	}

	public static void scrollDown(int pixels) {
		try {
			javaScriptExecutor = (JavascriptExecutor) driver;
			javaScriptExecutor.executeScript("window.scrollBy(0," + pixels + ")", "");
			// Scrolls down by the specified pixels
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING SCROLL DOWN");
		}
	}

	// Method to scroll up the page by a specified number of pixels
	public static void scrollUp(int pixels) {
		try {
			javaScriptExecutor = (JavascriptExecutor) driver;
			javaScriptExecutor.executeScript("window.scrollBy(0,-" + pixels + ")", "");
			// Scrolls up by the specified pixels
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING SCROLLUP");
		}
	}

	public static void horizontalRight(int pixels) {
		try {
			javaScriptExecutor = (JavascriptExecutor) driver;
			javaScriptExecutor.executeScript("window.scrollBy(arguments[0], 0)", pixels);
			// Scrolls horizontally to the right
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING HORIZONTALRIGHT");
		}
	}

}
