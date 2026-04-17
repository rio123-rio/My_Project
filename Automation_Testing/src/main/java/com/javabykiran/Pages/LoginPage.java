package com.javabykiran.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Initialize{

	@FindBy(id="login-username") private static WebElement txtEmail;
	@FindBy(id="login-password") private static WebElement txtPassword;
	@FindBy(xpath="//button[@name='submit']") private static WebElement btnLogin;
	@FindBy(id="login-username-error") private static WebElement userError;
	@FindBy(xpath="//*[@id=\"main_content\"]/div[1]/ul/li") private static WebElement passError;
	@FindBy(xpath="//label[@for='login-remember']") private static WebElement text;
	@FindBy(xpath="//*[@id=\"ccpower\"]/div/p/a") private static WebElement button;
	@FindBy(xpath="//*[@id=\"login_form\"]/div[3]/div/p/a") private static WebElement forgotBtn;
	@FindBy(name="email") private static WebElement email;
	@FindBy(xpath="//*[@id=\"recover_password\"]/div/input") private static WebElement clickk;
	@FindBy(xpath="//li[contains(text(),'If we were ')]") private static WebElement textCopy;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	
	public void enterEmail(String email)
	{
		txtEmail.sendKeys(email);
	}
	public void enterPassword(String password)
	{
		txtPassword.sendKeys(password);
	}
	public void clickLogin()
	{
		btnLogin.click();
	}
	public String errorUser() {
		return userError.getText();
	}
	public String errorPass() {
		return passError.getText();
	}
	public boolean textCheck() {
		return text.isDisplayed();
	}
	public void clickButton() {
		button.click();
	}
	public void clickForgotPassBtn() {
		forgotBtn.click();
	}
	public void emailPass(String forgotEmail) {
		email.sendKeys(forgotEmail);
	}
	public void clickSubmit() {
		clickk.click();
	}
	public boolean checkText() {
		return textCopy.isDisplayed();
	}
}
