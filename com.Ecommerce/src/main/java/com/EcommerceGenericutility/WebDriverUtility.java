package com.EcommerceGenericutility;

import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility implements IAutocostant{

	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
		
	}
	public void implicitwait(WebDriver driver,int second) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TIMESECOND));
	}
	public void launchApplication(WebDriver driver, String url) {
		driver.get(url);
	} 

	
}
