package com.qa.automationTesting.test;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.automationTesting.baseTest.BaseTest;

public class Registered_Test extends BaseTest
{
	@Test(dataProvider="readExcel")
	public void validateTheSuccessfullRegistrations(HashMap<String,String> testData) throws InterruptedException
	{   home.naviagteToRegisterPage();
		register.registerTheUser(testData);
		
		
	}
}
