package com.saucedemotasks_1;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.base_class.Baseclass_Saucedemo;
import com.saucedemo_pom_classes.CartPage;
import com.saucedemo_pom_classes.CheckoutPage;
import com.saucedemo_pom_classes.ProductPage;

public class Checkout extends Baseclass_Saucedemo {
     @Test(groups="regression")
     public void checkout() throws InterruptedException, EncryptedDocumentException, IOException {
    	 String FirstName = Excel.toReadDatafromExcel("Sheet1", 1, 0);
    	 String LastName = Excel.toReadDatafromExcel("Sheet1", 1, 1);
    	 int PostalCode = Excel.toReadNumericDatafromExcel("Sheet1", 1, 2);
    	 
    	//Add Suacelabbag to cart
     	 ProductPage product=new ProductPage(driver);
     	 product.getAddToCart().click();
     	 //open cart
     	 product.getCart().click();
     	 
     	 //click checkout the product in cart page
     	 CartPage cart=new CartPage(driver);
     	 cart.getCheckout().click();
     	 
     	 //Enter Check information
     	 CheckoutPage checkout=new CheckoutPage(driver);
     	 checkout.getFirstname().sendKeys(FirstName);
     	 checkout.getLastName().sendKeys(LastName);
     	 checkout.getPostalCode().sendKeys(String.valueOf(PostalCode));
     	 //Click continue
     	 checkout.getContinue().click();
     	 System.out.println("Checkout Information Submitted Successfully");
     	 Thread.sleep(3000); 	 
    	    	 
     }
}