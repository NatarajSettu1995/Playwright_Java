package com.qa.automationTesting.pages;

import com.microsoft.playwright.Page;

public class Home 
{
Page page;	

//Constructore for page initiation
public Home(Page page)
{
	this.page=page;
}

//Page object as strings
String btn_SkipSignIn="button#btn2";

public String naviagteToRegisterPage()
{
	page.locator(btn_SkipSignIn).click();
	return page.locator("h2").textContent();
	
}


}
