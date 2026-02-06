package com.Ecommerce.Cart;

import org.testng.annotations.Test;

import com.EcommerceGenericutility.Basetest;
import com.ecommerce.objectRepository.Landingpage;

public class AddToCart extends Basetest {

	@Test
	public void AddTocartFunctionality() {
		Landingpage l = new Landingpage(driver);
		l.getAddtocartGiftcart().click();
	}
	

}
