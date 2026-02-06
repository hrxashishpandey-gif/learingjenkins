package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Landingpage extends Baseclass {

	public Landingpage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(linkText = "Register") private WebElement registerLink;
	@FindBy(xpath = "//a[text()='$25 Virtual Gift Card']/../..//input[@type='button']") private WebElement addtocartGiftcart;

	public WebElement getRegisterLink() {
		return registerLink;
	}
	@FindBy(xpath = "//a[@class='ico-login']")
	private WebElement loginLink;

	public WebElement getLoginLink() {
		return loginLink;
	}

	public WebElement getAddtocartGiftcart() {
		return addtocartGiftcart;
	}
	
	
}
