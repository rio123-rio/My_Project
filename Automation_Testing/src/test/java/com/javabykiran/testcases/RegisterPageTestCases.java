package com.javabykiran.testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.javabykiran.base.BaseClass;

public class RegisterPageTestCases extends BaseClass{

	@Test(enabled = false)
	public void loginHere()
	{
		lp.clickregister();
		register.clickLoginHere();
		Assert.assertEquals(register.checkText(), "Login");
	}
	
	@Test(dataProvider = "data_Register",enabled=false)
	public void testRegister(String title,String new_name,String new_last_name,String new_email,
			String new_phone,String new_mobile,String new_password,String new_confirm,String isTrue) {
		
		lp.clickregister();
		register.Title(title);
		register.name(new_name);
		register.last_name(new_last_name);
		register.email(new_email);
		register.phone(new_phone);
	    register.mobile(new_mobile);
	    register.password(new_password);
	    register.confirmPass(new_confirm);
	    register.checkBox();
	    register.checkBoxMail();
	    register.clickRegister();
	    
	    if(isTrue.equals("1")) {
	    	Assert.assertTrue(register.msgSuccess().contains("Your email address has been added to our mailing list."));
	    }else if(isTrue.equals("2")) {
	    	Assert.assertTrue(register.InvalidEmail().contains("Please enter a valid email address."),"Invalid message!!!");
	    }else if(isTrue.equals("3")) {
	    	Assert.assertTrue(register.EnterName().contains("Please enter your first name."),"Message is not displying");
	    }else if(isTrue.equals("4")) {
	    	Assert.assertEquals(register.checkNumber().length(), 10,"Mobile Number should accepted 10 digits");
	    }else if(isTrue.equals("5")) {
	    	Assert.assertEquals(register.invalidPassError(), "Your passwords do not match.","Invalid Message!!!");
	    }else if(isTrue.equals("6")) {
	    	Assert.assertEquals(register.confPassError(), "Your passwords do not match.","Invalid Message!!!");
	    }
		
	}
	@DataProvider(name = "data_Register")
	public String[][] passRegisterData(){
		String [][] data = {{"Page","sai","bhosale","saibhosale@gmail.com","8888999920",
			"9913141588","Sai@123","Sai@123","1"},
				
				{"Page","sai","bhosale","sai121122","8888999920",
				"9913141588","Sai@123","Sai@123","2"},
				
				{"Page","","bhosale","saibhosale@gmail.com","8888999920",
					"9913141588","Sai@123","Sai@123","3"},
				
				{"Page","sai","bhosale","saibhosale@gmail.com","8888999920",
					"99131637383939","Sai@123","Sai@123","4"},
				
				{"Page","sai","bhosale","saibhosale@gmail.com","8888999920",
						"99131637383939","123","Sai@123","5"},
			
			{"Page","sai","bhosale","saibhosale@gmail.com","8888999920",
				"99131637383939","Sai@123","sai@12","6"}};
		
		return data;
	}
	
	@Test(enabled=false)
	public void testTermsCondition() {
		lp.clickregister();
		register.clickTermsCondition();
		 for (String windowHandle : driver.getWindowHandles()) {
		        driver.switchTo().window(windowHandle);
		    }
		
		Assert.assertEquals(register.checkTermsCondition(),"Terms and Conditions","Text doesnt match!!!");
	}
}
