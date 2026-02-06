package com.Ecommerece.Register;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.EcommerceGenericutility.Basetest;
import com.ecommerce.objectRepository.Landingpage;
import com.ecommerce.objectRepository.RegisterPage;

public class RegisterTest extends Basetest{
	@DataProvider(name = "RegisterData")
	public Object[][]  getRegisterdata() throws EncryptedDocumentException, IOException{
		return e.getMultipleData(EXCELFILE, REG_SHEET);
		
	}
	@Test(dataProvider = "RegisterData")
	public void ragisterFunctionality(String firstname, String lastName, String email, String pass) {
		Landingpage l = new Landingpage(driver);
		l.getRegisterLink().click();
		RegisterPage r = new RegisterPage(driver);
		r.automateRegister(firstname, lastName, email, pass);
	}

}
