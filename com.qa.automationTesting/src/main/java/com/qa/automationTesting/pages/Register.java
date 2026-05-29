package com.qa.automationTesting.pages;

import java.util.HashMap;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Register 
{
	
Page page;
public Register(Page page)
{
	this.page=page;
}

//
String txt_FirstName_placeHolder="First Name";
String txt_LastName_placeholder="Last Name";
String txt_Address_css="textarea[ng-model='Adress']";
String txt_Email_css="input[type='email']";
String txt_Phone_css="input[type='tel']";
String radio_Gender_Male="input[value='Male']";
String radio_Gender_Female="input[value='FeMale']";
String txt_selectCountry_css="span[aria-labelledby='select2-country-container']";
String txt2_SelectCountySearchBox_css="input[class='select2-search__field']";

public Locator radioButton_Gender(String male_Female)
{
	String radio="input[value='"+male_Female+"']";
	return page.locator(radio);
	
}

public void registerTheUser(HashMap<String,String> testData)
{
page.getByPlaceholder(txt_FirstName_placeHolder).type(testData.get("FirstName"));	
page.getByPlaceholder(txt_LastName_placeholder).fill(testData.get("LastName"));
page.locator(txt_Address_css).fill(testData.get("Address"));
page.locator(txt_Email_css).fill(testData.get("Email"));
radioButton_Gender(testData.get("Gender")).check();
page.locator(txt_selectCountry_css).click();
page.locator(txt2_SelectCountySearchBox_css).fill(testData.get("Country"));
page.locator(txt2_SelectCountySearchBox_css).press("Enter");

}
}

