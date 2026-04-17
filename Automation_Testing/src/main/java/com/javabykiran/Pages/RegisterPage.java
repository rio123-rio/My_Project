package com.javabykiran.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class RegisterPage extends Initialize{

	
	@FindBy(linkText = "Login here") private static WebElement linkLogin;
	@FindBy(xpath="//h2[text()='Login']") private static WebElement text;
	@FindBy(name="title") private static WebElement title;
	@FindBy(name="first_name") private static WebElement name;
	@FindBy(name="last_name") private static WebElement last_name;
	@FindBy(name="email") private static WebElement email;
	@FindBy(name="phone") private static WebElement phone;
	@FindBy(name="mobile") private static WebElement mobile;
	@FindBy(name="password") private static WebElement password;
	@FindBy(name="passconf") private static WebElement confirm_pass;
	@FindBy(xpath="//input[@id='terms']") private static WebElement termsCheck;
	@FindBy(xpath="//input[@id='mailing']") private static WebElement mailCheck;
	@FindBy(xpath="//*[@id=\"register_submit\"]") private static WebElement register;
	
//	validations
	
	@FindBy(xpath="//*[@id=\"main_content\"]/div[1]/ul/li") private static WebElement success;
	@FindBy(xpath="//*[@id=\"email-error\"]") private static WebElement invalidEmail;
	@FindBy(xpath="//*[@id=\"first_name-error\"]") private static WebElement enterName;
	@FindBy(id="mobile") private static WebElement mobile_count;
	@FindBy(xpath="//*[@id=\"passconf-error\"]") private static WebElement passError;
	@FindBy(xpath="//*[@id=\"passconf-error\"]") private static WebElement confPass;
	@FindBy(linkText = "Terms & Conditions") private static WebElement linkTermsCondition;
	@FindBy(xpath = "//h2[text()='Terms and Conditions']") private static WebElement textTermsCondition;
	
	public RegisterPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void clickLoginHere()
	{
		linkLogin.click();
	}
	
    public String checkText() {
    	return text.getText();
    }
    public void Title(String titlee) {
    	title.sendKeys(titlee);
    }
	public void name(String namee) {
		name.sendKeys(namee);
	}
	public void last_name(String last_namee) {
		last_name.sendKeys(last_namee);
	}
	public void email(String emaill) {
		email.sendKeys(emaill);
	}
	public void phone(String phonee) {
		phone.sendKeys(phonee);
	}
	public void mobile(String mobilee) {
		mobile.sendKeys(mobilee);
	}
	public void password(String passwordd) {
		password.sendKeys(passwordd);
	}
	public void confirmPass(String confirm) {
		confirm_pass.sendKeys(confirm);
	}
	public void checkBox() {
		termsCheck.click();
	}
	public void checkBoxMail() {
		mailCheck.click();
	}
	public void clickRegister() {
		register.click();
	}
	
//	validations
	public String msgSuccess() {
		return success.getText();
	}
	public String InvalidEmail() {
		return invalidEmail.getText();
	}
	public String EnterName() {
		return enterName.getText();
	}
	public String checkNumber() {
		return mobile_count.getAttribute("value");
	}
	public String invalidPassError() {
		return passError.getText();
	}
	public String confPassError() {
		return confPass.getText();
	}
	
	public void clickTermsCondition() {
		linkTermsCondition.click();
	}
	public String checkTermsCondition() {
		return textTermsCondition.getText();
	}
	
}
