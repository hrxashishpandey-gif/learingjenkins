package com.Ecommerce.Login;

import org.testng.annotations.Test;

import com.EcommerceGenericutility.Basetest;
import com.ecommerce.objectRepository.Landingpage;
import com.ecommerce.objectRepository.loginPage;

public class LoginTest extends Basetest {
	
	@Test
	
	
public void loginFunctionality() {
		Landingpage lp = new Landingpage(driver);
		lp.getLoginLink().click();
		loginPage lo = new loginPage(driver);
		lo.automateLoginFunctionality("ashish@gmail.com", "ashish@123");
		
	}
}
