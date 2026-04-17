package com.javabykiran.utilities;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.javabykiran.base.BaseClass;

public class MyListener extends BaseClass implements ITestListener  {

	@Override
	public void onTestStart(ITestResult result) {

		System.out.println("test case execution started " + result.getName());

	}

	@Override
	public void onTestSuccess(ITestResult result) {

		System.out.println("test case pass Successfully " + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {

		System.out.println("Test Case Failed: " + result.getName());
		String path= System.getProperty("user.dir")+"/Screenshots/"+result.getName()+".png";
		try {
			TakesScreenshot tks = (TakesScreenshot) driver;
			File src = tks.getScreenshotAs(OutputType.FILE);
			File dest = new File(path);
			FileHandler.copy(src, dest);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("test case is Skipped " + result.getName());
	}

	@Override
	public void onFinish(ITestContext context) {

		System.out.println("Test Execution completed !!");
	}

}
