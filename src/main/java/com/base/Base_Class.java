package com.base;
import java.awt.Robot;
import java.io.File;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base_Class {
	
	
	public static WebDriver driver;
	private static long sec;
	private static WebDriverWait wait;
	private static JavascriptExecutor js;
	private static Select select;
	private static Actions action;
	private static Robot robot;
	protected static WebDriver launchBrowser(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}else if(browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
				
			}else if(browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}
			}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING BROWSER LAUNCH");
		}
		driver.manage().window().maximize();
		return driver;
	}
	
	protected static void launchUrl(String url) {
		try {
			driver.get(url);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING URL LAUNCH");
			}
	}
	
	protected static void browserTermination(String value) {
		try {
			if (value.equalsIgnoreCase("quit")) {
			driver.quit();
		}else if (value.equalsIgnoreCase("close")) {
			driver.close();
		}
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING BROWSER TERMINATION");
		}
	}
	
	protected static void passInput(WebElement element, String value) {
		try {
			element.clear();
			element.sendKeys(value);
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING VALUE PASSING");
		}
	}
	
	protected static void clickOnElement(WebElement element) {
		try {
			element.click();
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING ELEMENT CLICK");
		}
	}
	
	protected static String getText(WebElement element){
		try {
			 element.getText();
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING GET TEXT");
		}
		return null;
	}
	
	protected static String getWebPageFunctions(String value) {
		try {
			if(value.equalsIgnoreCase("title")) {
				driver.getTitle();
			}else if (value.equalsIgnoreCase("current url")) {
				driver.getCurrentUrl();
			}
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING GET WEB PAGE FUNCTON ");
		}
		return value;
	}
	
	protected static void navigateTo(String url) {
		try {
			driver.navigate().to(url);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING NAVIGATE TO WINDOW");
		}
	}
	
	protected static void navigateWindow(String types) {
		try {
			if (types.equalsIgnoreCase("back")){
				driver.navigate().back();
	
			}else if(types.equalsIgnoreCase("forward")) {
				driver.navigate().forward();
				
			}else if  (types.equalsIgnoreCase("refresh")) {
				driver.navigate().refresh();
				
			}
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING NAVIGATION ");
		}
	}
	
	protected static boolean elementStates(WebElement element, String value) {
		try {
			if(value.equalsIgnoreCase("is enabled")) {
				element.isEnabled();
				
			}else if (value.equalsIgnoreCase("is displayed")) {
				element.isDisplayed();
				
			}else if (value.equalsIgnoreCase("is selected")) {
				element.isSelected();
			}
		} catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING ELEMENT STATE ");
		}
		return false;
	}
	

	protected static void implicitwait(int seconds) {
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING IMPLICIT WAIT");
		}
	}
	
	protected static void explicitWait(WebElement element, int i) {
		try {
			wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
			wait.until(ExpectedConditions.visibilityOf(element));
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING EXPLICIT WAIT");
		}
	}
	
	protected static void scroll(WebElement element, String value) {
		try {
			js = (JavascriptExecutor) driver;
			if (value.equalsIgnoreCase("scroll down")) {
				js.executeScript("arguments[0],scrollIntoView(true)", element);
			}else if (value.equalsIgnoreCase("scroll up")) {
				js.executeScript("arguments[0], scrollIntoView(false)", element);
			}
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING SCROLL ELEMENT");
		}
	}
	
	protected static WebElement getFirstSelectedOption(WebElement element) {
		try {
			select = new Select(element);
			return select.getFirstSelectedOption();
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING GET SELECTED OPTIONS");
		}
		return null;
		
	}
	
	protected static List<WebElement> getAllSelectedOptions(WebElement element){
		try {
			select = new Select(element);
			return select.getAllSelectedOptions();
		}catch (Exception e) {
		Assert.fail("ERROR : OCCURED DURING GET ALL SELECTED OPTIONS");
		
	}
		return null;
	
	}
	
	protected static boolean isMultiple(WebElement element) {
		try {
			select = new Select(element);
			return select.isMultiple();
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING CHECK MULTIPLE ");
		}
		return false;
	}
	
	protected static void jsClick(WebElement element) {
		try {
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();",element);
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING SCROLL ELEMENT");
		}
	}
	
	protected static void jsSetValue(WebElement element, String value) {
		try {
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();",element, value);
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING SCROLL ELEMENT");
		}
	}
	
	protected static void dynamicScreenShot(String fileName) {
		try {
			Date currentDate = new Date();
			String dateFile = currentDate.toString().replace(" "," ").replace(" "," ");
			File screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(screenShot, new File(".//Screenshot//"+ fileName + "_" + dateFile +".png"));
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING DYNAMIC SCREENSHORT");
		}
	}
	
	protected static void frameSwitch(String value) {
		try {
			if(value.equalsIgnoreCase("index")) {
				driver.switchTo().frame(Integer.parseInt(value));
				
			}else if (value.equalsIgnoreCase("value")) {
				driver.switchTo().frame(value);
				
			}else if (value.equalsIgnoreCase("parent frame")) {
				driver.switchTo().parentFrame();
			}
		} catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING SWITCHING FRAMES ");
		}
	}
	
	protected static void actionDragDrop(WebElement srcElement, WebElement desElement) {
		try {
			action = new Actions(driver);
			action.dragAndDrop(srcElement, desElement);
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING PERFORMING ACTION ");
		}
	}
	
	protected static void robotKey(int key) {
		try {
			robot = new Robot();
			robot.keyPress(key);
			robot.keyRelease(key);
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING PERFORM KEY FUNCTIONS");
		}
	}
	
	protected static String handleAlerts(String type) {
		try {
			Alert a = driver.switchTo().alert();
			if(type.equalsIgnoreCase("accept")) {
				a.accept();
				
			}else if (type.equalsIgnoreCase("dismiss")) {
				a.dismiss();
				
			}else if (type.equalsIgnoreCase("text")) {
				String text = a.getText();
				return text;
			}
		} catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING SWITCHING FRAMES ");
		}
		return null;
	}
	
	protected static void alertPassInput(String type, String value) {
		try {
			Alert a = driver.switchTo().alert();
			a.sendKeys(value);
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING ALERT HANDLING");
		}
	}
	
	protected static void actionsPerfom(WebElement element, String type) {
		try {
			action = new Actions(driver);
			
			if (type.equalsIgnoreCase("mouseover")) {
				action.moveToElement(element).perform();
				
			}else if (type.equalsIgnoreCase("right click")) {
				action.moveToElement(element).perform();
				
			}else if (type.equalsIgnoreCase("double click")) {
				action.moveToElement(element).perform();
				
			}
		}catch (Exception e) {
				Assert.fail("ERROR : OCCURE PERFORMING ACTION");
			}
	}
	
	protected static List<WebElement> getOptions(WebElement element){
		try {
			select = new Select(element);
			List<WebElement> options = select.getOptions();
			return options;
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING OPTIONS GET");
		}
		return null;
	}
	
	
	protected static void selectOptions(WebElement element,String type, String value) {
		try {
		       select = new Select(element);
		
			if (type.equalsIgnoreCase("text")) {
				select.selectByVisibleText(value);
				
			}else if(type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
				
			}else if(type.equalsIgnoreCase("value")) {
				select.selectByValue(value);
			}
			}catch(Exception e) {
			Assert.fail("ERROR: OCCURED DURING BROWSER LAUNCH");
	
			}
	}
}
