package com.saucedemotasks_1;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.base_class.Baseclass_Saucedemo;
import com.saucedemo_pom_classes.CartPage;
import com.saucedemo_pom_classes.ProductPage;

public class RemoveFromCart extends Baseclass_Saucedemo{
    @Test(groups="regression")
    public void removeItem() throws InterruptedException {
    	//Product Page(add the suace back pack)
    	ProductPage product=new ProductPage(driver);
    	//select the sauce lab bag in cart
    	product.getAddToCart().click();
    	//select cart
    	product.getCart().click();
    	
    	//remove the item from the cart
    	CartPage cart=new CartPage(driver);
    	//click remove item
    	cart.getRemove().click();
    	
    	//wait until the product disappears from cart
    	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("cart_item")));
    	
    	//verify cart
    	String cartItems = cart.getShoppingCartList().getText();
    	System.out.println("card details after removal: " + cartItems);
    	
    	Assert.assertFalse(cartItems.contains("Sauce Labs Backpack"), "Product is still present in  the cart");
    }
}
