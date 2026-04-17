package com.javabykiran.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.javabykiran.Pages.LandingPage;
import com.javabykiran.Pages.LoginPage;
import com.javabykiran.Pages.RegisterPage;

public class BaseClass {
	    public  static WebDriver driver;
	    public static  LandingPage lp;
	    public LoginPage login;
	    public   RegisterPage register;

	  
	    @Parameters({"browser","url"})
	    @BeforeMethod
	    public void setUp(String brName, String URL){
	    	
	        if (brName.equalsIgnoreCase("chrome")) {
	        	driver = new ChromeDriver();

	        } else if (brName.equalsIgnoreCase("firefox")) {
	         
	            driver = new FirefoxDriver();

	        } else if (brName.equalsIgnoreCase("ie")) {
	         
	            driver = new InternetExplorerDriver();

	        } else {
	            System.out.println("Invalid Browser!!!");
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get(URL);

	        lp = new LandingPage(driver);
	        
	        login= new LoginPage(driver);
	        register= new RegisterPage(driver);
	    }

//	    @AfterMethod
//	    public void tearDown() {
//	        if (driver != null) {
//	            driver.quit();
//	        }
//	    }
	}
