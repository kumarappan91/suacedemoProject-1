package com.saucedemo_pom_classes;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	private WebElement AddToCart;
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	private WebElement cart;
	@FindBy(xpath="//select[@class='product_sort_container']")
	private WebElement dropdown;
	@FindBy(css=".inventory_item_name")
	private List<WebElement> allItems;
	
	public WebElement getAddToCart() {
		return AddToCart;
	}
	public WebElement getCart() {
		return cart;
	}
	public WebElement getDropdown() {
		return dropdown;
	}
	public List<WebElement> getAllItems() {
		return allItems;
	}
	
}
