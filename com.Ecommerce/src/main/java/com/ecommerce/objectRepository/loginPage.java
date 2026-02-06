package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage extends Baseclass {
public loginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

@FindBy(id="Email")
private WebElement emailTextField;

@FindBy(id="Password")
private WebElement passwordTextField;

@FindBy(id="Rememberme")
private WebElement RememberMeCheckBox;

@FindBy(linkText="Forgot password?")
private WebElement forgotpasswordButton;

@FindBy(xpath="//input[@value='log in']")
private WebElement logingButton;

public void automateLoginFunctionality(String email,String password) {
	emailTextField.sendKeys(email);
	passwordTextField.sendKeys(password);
	RememberMeCheckBox.click();
	logingButton.click();
}
}
