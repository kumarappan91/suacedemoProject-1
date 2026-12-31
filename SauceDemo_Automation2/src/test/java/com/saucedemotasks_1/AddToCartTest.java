package com.saucedemotasks_1;


import org.testng.annotations.Test;

import com.base_class.Baseclass_Saucedemo;
import com.saucedemo_pom_classes.CartPage;
import com.saucedemo_pom_classes.ProductPage;

public class AddToCartTest extends Baseclass_Saucedemo {
	    @Test(groups="smoke")
	    public void AddToCart() throws InterruptedException {
	    //Product Page(add the suace back pack)
		ProductPage product=new ProductPage(driver);
		product.getAddToCart().click();
		product.getCart().click();
		
		//Cartpage(locate the suacelab bag is displaying in cart or not)
		CartPage cart=new CartPage(driver);	
		//get cart name in the product page
		String ActualProduct = cart.getSauceLabBag().getText();
		
		//Print Actual Product Name
		System.out.println("Actual Product in cart: "+ ActualProduct);
		Thread.sleep(3000);
			
		//The Code was updated
	}
}
