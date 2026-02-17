package Vishaltawateacademy.testcomponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;




import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Vishaltawateacademy.pageobject.Landingpage;

public class base {
	public WebDriver driver;
	public Landingpage lp;
public WebDriver initalizeddriver() throws IOException
{
	Properties prop=new Properties();
	FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//Vishaltawateacademy//resouces//Globaldata.properties");
	prop.load(fis);
	
	String browsername=System.getProperty("browser")!=null ? System.getProperty("browser"):prop.getProperty("browser");
	prop.getProperty("browser");
	
	if(browsername.contains("chrome"))
	{
		ChromeOptions options = new ChromeOptions();
	    if(browsername.contains("headless"))
	    {
	    	options.addArguments("headless");
	    }
	 driver= new ChromeDriver(options);
	 driver.manage().window().setSize(new Dimension(1440,990));
	 
	}
	else if(browsername.equalsIgnoreCase("edge"))
	{
		WebDriver driver= new EdgeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	return driver;
}

@BeforeMethod(alwaysRun=true)
public Landingpage launchapplication() throws IOException
{
	driver=initalizeddriver();
	lp=new Landingpage(driver);
	lp.geturl();
	return lp;
}

public  List<HashMap<String, String>> getjsondataTomap(String FilePath) throws IOException
{
	String jsoncontent=FileUtils.readFileToString(new File(FilePath)
			,StandardCharsets.UTF_8);
ObjectMapper Mapper=new ObjectMapper();
List<HashMap<String,String>>Data=Mapper.readValue(jsoncontent, new TypeReference<List<HashMap<String,String>>>(){});
return Data;	
	}

@AfterMethod (alwaysRun=true)
public void teardown() {
	driver.quit();
	
}

public String getScreenshot(String testcasename,WebDriver driver) throws IOException
{
	TakesScreenshot ts=(TakesScreenshot)driver;
	File source=ts.getScreenshotAs(OutputType.FILE);
	File Files=new File(System.getProperty("user.dir")+"//reports//"+ testcasename +".png");
	FileUtils.copyFile(source, Files);
	return System.getProperty("user.dir")+"//report//"+testcasename+".png";
}

}
