package Vishaltawateacademy.resouces;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsNG 
{
	public static ExtentReports getReportObject() {
		
	String path=System.getProperty("user.dir")+"\\reports\\index.html";
	ExtentSparkReporter reports=new ExtentSparkReporter(path);
	reports.config().setReportName("Web Automation Result");
	reports.config().setDocumentTitle("test Result");
	ExtentReports  extent=new ExtentReports();
	extent.attachReporter(reports);
	extent.setSystemInfo("Tester","Vishal");
	return extent;
	
	}
}
