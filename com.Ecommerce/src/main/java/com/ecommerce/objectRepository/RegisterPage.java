package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends Baseclass {

	public RegisterPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(id="gender-male") private WebElement maleradioButton;
	@FindBy(id="gender-female") private WebElement genderfemaleradioButton;
	@FindBy(id="FirstName") private WebElement FirstNametextFild ;
	@FindBy(id="LastName") private WebElement LastNametextFild;
	@FindBy(id="Email") private WebElement EmailtextField;
	
	@FindBy(id="Password") private WebElement Password_tectFild;
	@FindBy(id="ConfirmPassword") private WebElement ConfirmPassword_textFild;
	@FindBy(id="register-button") private WebElement registerbutton;
	@FindBy(linkText = "Log out") private WebElement Logoutlink;
	public void automateRegister(String firstName,String lastName,String email,String pass) {
maleradioButton.click();
FirstNametextFild.sendKeys(firstName);
LastNametextFild.sendKeys(lastName);
EmailtextField.sendKeys(email);
Password_tectFild.sendKeys(pass);
ConfirmPassword_textFild.sendKeys(pass);
registerbutton.click();
Logoutlink.click();

	}}
