package com.EcommerceGenericutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class Basetest implements IAutocostant {
	public FileUtility f = new FileUtility();
	public WebDriverUtility w = new WebDriverUtility();
	public ExcelUtility e = new ExcelUtility();
	public WebDriver driver;

	@BeforeClass
	public void setUp() throws IOException {
		String browser = f.readDataFromProperty(PROPATH, "browser");
		String url = f.readDataFromProperty(PROPATH, "url");
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
		default:
			Reporter.log("Invalid browser");
		}
		w.maximize(driver);
		w.implicitwait(driver, TIMESECOND);
		w.launchApplication(driver, url);

	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	

}