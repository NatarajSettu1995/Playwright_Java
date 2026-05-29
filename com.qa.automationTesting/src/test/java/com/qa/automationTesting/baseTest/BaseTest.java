package com.qa.automationTesting.baseTest;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Page;
import com.qa.automationTesting.factory.Factory;
import com.qa.automationTesting.pages.Home;
import com.qa.automationTesting.pages.Register;

public class BaseTest 
{
protected Home home;
protected Factory factory;
protected Page page;
protected Register register;
@BeforeTest
@Parameters("browser")
public void setup(String browser)
{   factory=new Factory();
	page=factory.init(browser);
    home=new Home(page);
    register=new Register(page);
    
}






@AfterTest
public void tearDown()
{
	page.context().browser().close();
	

}

@DataProvider(parallel = true)
public Iterator<HashMap<String,String>> readExcel(Method method) throws IOException
{
	
List<HashMap<String,String>> map=Factory.readExcel(method.getName(), "Register");

return map.iterator();
	
}
}
