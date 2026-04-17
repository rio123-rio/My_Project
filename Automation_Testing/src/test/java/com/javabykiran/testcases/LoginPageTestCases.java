package com.javabykiran.testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.javabykiran.base.BaseClass;

public class LoginPageTestCases extends BaseClass{

	@Test(dataProvider = "login",enabled = false)
	public void testLogin(String userName,String pass,String isTrue)
	{
		lp.clickLogin();
		login.enterEmail(userName);
		login.enterPassword(pass);
		login.clickLogin();
		
		if(isTrue.equals("1")) {
		Assert.assertEquals(driver.getCurrentUrl(), "https://javabykiran.in/other/CC/index.php?_a=account");
		}else if(isTrue.equals("2")) {
			Assert.assertEquals(login.errorUser(), "Please enter a valid email address.");
		}else  if(isTrue.equals("3")) {
			Assert.assertEquals(login.errorPass(), "Invalid username or password");
		}else if(isTrue.equals("4")) {
			Assert.assertEquals(login.errorUser(), "Please enter a valid email address.");
		}
	}
	@DataProvider(name="login")
	public String[][] testData(){
		String[][] data = {{"sai123@gmail.com","sai@1234","1"},{"sai123","sai@1234","2"},
				{"sai123@gmail.com","sai","3"},{"sai123","sai","4"}};
		return data;
	}
	
	@Test(enabled=false)
	public void checkText() {
		lp.clickLogin();
		login.textCheck();
		
		Assert.assertTrue(login.textCheck(),"Message is not displayed");
	}
	@Test(enabled = false)
	public void cubeCart() {
		lp.clickLogin();
		login.clickButton();
		
		Assert.assertEquals(driver.getCurrentUrl(),"https://www.cubecart.com/","URL doesn't Match!!!");
	}
	
	@Test(dataProvider = "submit",enabled=false)
	public void forgotPassword(String Email) {
		lp.clickLogin();
		login.clickForgotPassBtn();
		login.emailPass(Email);
		login.clickSubmit();
		
		Assert.assertTrue(login.checkText(),"text is not displayed!!!");
	}
	@DataProvider(name="submit")
	public String[][] passData() {
		String[][] data = {{"saibhosale@gmail.com"}};
		return data;
	}
}

