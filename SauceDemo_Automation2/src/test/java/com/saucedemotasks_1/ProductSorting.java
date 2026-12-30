package com.saucedemotasks_1;


import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.base_class.Baseclass_Saucedemo;
import com.saucedemo_pom_classes.ProductPage;

public class ProductSorting extends Baseclass_Saucedemo {
	@Test(groups="regression")
	public void products() {
	//Locate the Dropdown and select sorting
		ProductPage Products=new ProductPage(driver);
		WebElement sort = Products.getDropdown();
		webdriver.select(1, sort);
		
		//verify
		List<WebElement> allnames = Products.getAllItems();
		System.out.println(allnames.size());
		for(WebElement ele:allnames) {
			System.out.println(ele.getText());
		}
	}
}
