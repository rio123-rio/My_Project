package com.javabykiran.testcases;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.javabykiran.base.BaseClass;

public class LandingPageTestCases extends BaseClass{
	
	@Test(dataProvider = "td", enabled = false)
	public void searchproduct(String product,String isValid)	
	{
    
      lp.serachOurStore(product);
      lp.clickSearchButton();
      
      if(isValid.equals("1"))
      {
    	  Assert.assertEquals(lp.validProduct(), "Search results");
      }else if(isValid.equals("2"))
      {
    	  Assert.assertEquals(lp.InValidProduct(), "No products found.");
      }
	}
	
	@DataProvider(name="td",indices = 0)
	public String[][] testData()
	{
		 String data[][]= {{"laptop","1"},{"rocket","2"},{"gmail.com","2"},{"12345","2"}};
		 return data;
	}
	
	@Test(enabled=false)
	void btnCurrency() {
		lp.DropDownCurrency();
		lp.selectIndiaCurrency();
	}
	
	@Test(enabled=false)
	void btnSmart() {
		lp.clickSmart();
		Assert.assertTrue(lp.messageSmart(),"Message is not displayd.");
	}
	
	@Test(enabled= false)
	void btnSaleItem() {
		lp.clickSale();
		Assert.assertTrue(lp.messageSaleItem(),"Message  is not displayd");
	}
	@Test(enabled=false)
	void btn_advSearch() {
		lp.click_advSearch();
		Assert.assertTrue(lp.messageAdvSearch(),"Message is Invalid");
	}
	@Test(enabled=false)
	void message() {
		Assert.assertEquals(lp.fetch_Title(),"Welcome to My Store","Invalid Message!!!");
	}
	@Test(enabled=false)
	void btnAboutUs() {
		lp.clickAboutUs();
		Assert.assertTrue(lp.textAboutUs(),"Message Is Invalid");
	}
	@Test(enabled = false)
	void btnTermsCondtion() {
		lp.clickTermsConditions();
		Assert.assertTrue(lp.textTermsConditions(),"Message is Invalid");
	}
	@Test(enabled=false)
	void btnprivacyPolicy() {
		Assert.assertTrue(lp.enabledPrivacyPolicy(),"Link is Not Enabled!!!");
	}
	@Test(enabled=true)
	void btnContactUs() {
		Assert.assertTrue(lp.enabledContactUs(),"Link is not enbaled!!!");
	}
	
}
