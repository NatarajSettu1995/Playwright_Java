package com.qa.automationTesting.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.automationTesting.baseTest.BaseTest;

public class Home_Test extends BaseTest
{
@Test
public void validateThePageSuccessfullyNavigatedToRegisterPage()
{
	Assert.assertEquals(home.naviagteToRegisterPage(),"Register");
}
}
