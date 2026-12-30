package com.saucedemo_pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	public CheckoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
     @FindBy(id="first-name")
     private WebElement Firstname;
     @FindBy(id="last-name")
     private WebElement LastName;
     @FindBy(id="postal-code")
     private WebElement PostalCode;
     @FindBy(id="continue")
     private WebElement Continue;
	public WebElement getFirstname() {
		return Firstname;
	}
	public WebElement getLastName() {
		return LastName;
	}
	public WebElement getPostalCode() {
		return PostalCode;
	}
	public WebElement getContinue() {
		return Continue;
	}
     
}
