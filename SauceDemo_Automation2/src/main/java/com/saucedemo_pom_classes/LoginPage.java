package com.saucedemo_pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
   public LoginPage(WebDriver driver) {
	   PageFactory.initElements(driver, this);
   }
   @FindBy(name="user-name")
   private WebElement UserName;
   @FindBy(name="password")
   private WebElement password;
   @FindBy(id="login-button")
   private WebElement Login;
   
public WebElement getUserName() {
	return UserName;
}
public WebElement getPassword() {
	return password;
}
public WebElement getLoginButton() {
	return Login;
}
   
}
