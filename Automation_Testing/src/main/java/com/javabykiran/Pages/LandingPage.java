package com.javabykiran.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends Initialize{
	
	@FindBy(name="search[keywords]") private static WebElement txtSerach;
	@FindBy(xpath="//button[@type='submit']") private static WebElement btnSerach;
	@FindBy(linkText ="Login") private static WebElement linkLogin;
	@FindBy(linkText = "Register") private static WebElement linkRegister;
	
	@FindBy(xpath="//h2[text()='Search results']") private static WebElement validProductText;
	@FindBy(xpath="//li[text()='No products found.']")private static WebElement inValidProductText;
	@FindBy(xpath="//*[@id=\"box-currency\"]/a") private static WebElement currency;
	@FindBy(xpath="//*[@id=\"currency-switch\"]/li[6]/a") private static WebElement clickIndia;
	@FindBy(xpath="//*[@id=\"box-navigation\"]/section/ul/li[2]/a") private static WebElement smart;
	@FindBy(xpath="//h2[text()='smart']") private static WebElement textSmart;
	@FindBy(xpath="//*[@id=\"box-navigation\"]/section/ul/li[3]/a") private static WebElement sale_items;
	@FindBy(xpath="//h2[text()='Sale Items']") private static WebElement textSaleItem;
	@FindBy(xpath="//*[@id=\"top_header\"]/div[2]/div[2]/div/div/form/div/div[1]/small/a") private static WebElement adv_Search;
    @FindBy(xpath="//h2[text()='Advanced Search']") private static WebElement textAdvSearch;
	@FindBy(xpath="//*[@id=\"content_homepage\"]/h1") private static  WebElement title;
	@FindBy(xpath="//a[@title='About Us']") private static WebElement aboutUs;
	@FindBy(xpath="//h2[text()='About Us']") private static WebElement messageaboutUs;
	@FindBy(xpath="//a[@title='Terms and Conditions']") private static WebElement termsConditions;
	@FindBy(xpath="//h2[text()='Terms and Conditions']") private static WebElement messagetermsConditions;
	@FindBy(linkText = "Privacy Policy") private static WebElement privacyPolicy;
	@FindBy(xpath="//a[@title='Contact Us']") private static WebElement contactUs;

    
	public LandingPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void serachOurStore(String product)
	{
		txtSerach.sendKeys(product);
	}
	public void clickSearchButton()
	{
		btnSerach.click();
	}
	
	public String validProduct()
	{
		return validProductText.getText();
	}
	public String InValidProduct()
	{
		return inValidProductText.getText();
	}
	
	public void clickLogin()
	{
		linkLogin.click();
	}
	public void clickregister()
	{
		linkRegister.click();
	}
	
	public void DropDownCurrency() {
		currency.click();
	}
	public void selectIndiaCurrency() {
			clickIndia.click();
	}
	public void clickSmart() {
		smart.click();
	}
	public boolean messageSmart() {
		return textSmart.isDisplayed();
	}
	public void clickSale() {
		sale_items.click();
	}
	public boolean messageSaleItem() {
		return textSaleItem.isDisplayed();
	}
	public void click_advSearch() {
		adv_Search.click();
	}
	public boolean messageAdvSearch() {
		return textAdvSearch.isDisplayed();
	}
	public String fetch_Title() {
		return title.getText();
	}
	public void clickAboutUs() {
		aboutUs.click();
	}
	public boolean textAboutUs() {
		return messageaboutUs.isDisplayed();
	}
	public void clickTermsConditions() {
		termsConditions.click();
	}
	public boolean textTermsConditions() {
		return messagetermsConditions.isDisplayed();
	}
	public boolean enabledPrivacyPolicy() {
		return privacyPolicy.isEnabled();
	}
	public boolean enabledContactUs() {
		return contactUs.isEnabled();
	}
}
