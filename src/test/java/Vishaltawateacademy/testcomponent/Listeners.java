package Vishaltawateacademy.testcomponent;

import org.testng.ITestListener;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Vishaltawateacademy.resouces.ExtentReportsNG;



public class Listeners extends base implements ITestListener 
{
	ExtentTest test;
	ExtentReports extent= ExtentReportsNG.getReportObject();
	ThreadLocal<ExtentTest> extenttest=new ThreadLocal<ExtentTest>();
	
	 @Override
	    public void onTestStart(ITestResult result) {
		test= extent.createTest(result.getMethod().getMethodName());
		extenttest.set(test);
	 }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	    	extenttest.get().log(Status.PASS, "Test is Pass");
	    	
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	    	extenttest.get().fail(result.getThrowable());
	    	try {
				driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
	    	
	    	String filePath = null;
	    	try {
	    	 filePath =getScreenshot(result.getMethod().getMethodName(),driver);
	    		}catch (IOException e) {
	            e.printStackTrace();
	    		}
	    	extenttest.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
			}

	    @Override
	    public void onTestSkipped(ITestResult result) {}

	    @Override
	    public void onStart(ITestContext context) {}

	    @Override
	    public void onFinish(ITestContext context) {
	    	extent.flush();
	    }
	}
	
	
	
