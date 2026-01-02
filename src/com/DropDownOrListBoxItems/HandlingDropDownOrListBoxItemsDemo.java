package com.DropDownOrListBoxItems;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import utility.Helper;

import org.openqa.selenium.support.ui.Select;



public class HandlingDropDownOrListBoxItemsDemo {
	public WebDriver driver;
	
	
	@Test
	 public void DropDownListBoxDemo() throws InterruptedException {
	        	driver = Helper.startBrowser("Chrome");
	            driver.manage().window().maximize();
	            
	            
	            driver.get("https://testautomationpractice.blogspot.com/");
	            
	            
	            WebElement Country_Dropdown = driver.findElement(By.id("country"));
	            Select countrylist = new Select(Country_Dropdown);
	            countrylist.selectByIndex(9);
	            Thread.sleep(5000);
	            
	            
	            WebElement option = countrylist.getFirstSelectedOption();
				String countryindex = option.getText();
				System.out.println(countryindex);
				
				List<WebElement> country_list= countrylist.getOptions();
				int total_country= country_list.size();
				System.out.println("Total country count in Dropdown List:"+ total_country);
				
				
				
				for(WebElement ele: country_list) {
					String country_name = ele.getText();
					System.out.println("country names are:"+country_name);
					
				}
				
				driver.quit();
				
				
}

}