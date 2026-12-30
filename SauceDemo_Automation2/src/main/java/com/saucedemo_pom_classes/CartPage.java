package com.saucedemo_pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	public CartPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
      @FindBy(id="remove-sauce-labs-backpack")
      private WebElement remove;
      @FindBy(id="checkout")
      private WebElement Checkout;
      @FindBy(xpath="//div[text()='Sauce Labs Backpack']")
      private WebElement SauceLabBag;
      @FindBy(xpath="//div [@class='cart_list']")
      private WebElement ShoppingCartList;
	public WebElement getRemove() {
		return remove;
	}
	public WebElement getCheckout() {
		return Checkout;
	}
	public WebElement getSauceLabBag() {
		return SauceLabBag;
	}
	public WebElement getShoppingCartList() {
		return ShoppingCartList;
	}          
}