package Vishaltawateacademy.test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Vishaltawateacademy.pageobject.Cart;
import Vishaltawateacademy.pageobject.Checkoutpage;
import Vishaltawateacademy.pageobject.Confirmationpage;
import Vishaltawateacademy.pageobject.Landingpage;
import Vishaltawateacademy.pageobject.Orderpage;
import Vishaltawateacademy.pageobject.ProductCatlog;
import Vishaltawateacademy.testcomponent.Retry;
import Vishaltawateacademy.testcomponent.base;

public class Submitorder extends base {
	String productname="ZARA COAT 3";

@Test(dataProvider="getdata",groups={"Purchase"},retryAnalyzer = Retry.class)
public void Submitordertest(HashMap<String,String>input) throws IOException, InterruptedException {
		ProductCatlog pc=lp.Loginpage(input.get("email"),input.get("Password"));
		List<WebElement>Listofitem=pc.Listofitem();
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,1200)");
		pc.prodct(input.get("productname"));
//		Thread.sleep(2000);
		Cart cart=pc.getcart();
//		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,1200)");
		Boolean match=cart.verifyproductDisplay(input.get("productname"));
		Assert.assertTrue(match);
		Checkoutpage checkoutpage = cart.gotocheckout();
		checkoutpage.Selectcountry("India");
		Confirmationpage confirmationpage	=checkoutpage.submitorder();
		String text=confirmationpage.getconfirmation();
		Assert.assertTrue(text.equalsIgnoreCase("THANKYOU FOR THE ORDER."));		
	}

	@Test (dataProvider="getdata",groups="Purchase",dependsOnMethods="Submitordertest")
	public void orderhistorytest(HashMap<String,String>input)
	{
		ProductCatlog pc=lp.Loginpage(input.get("email"),input.get("Password"));
		Orderpage orderPage=pc.getorderpage();
		Assert.assertTrue(orderPage.verifyorderDisplay(input.get("productname")));
	}
	
	
//	@DataProvider
//	public Object[][] getdata()
//	{
//		return new Object[] []{{"vishaltawate143@gmail.com","Vishal@123","ZARA COAT 3"}};
//	}
	
	 @DataProvider
	 public Object[][] getdata() throws IOException
	 {
//		 HashMap<String,String> map=new HashMap<String,String>();
//		 map.put("email","vishaltawate143@gmail.com");
//		 map.put("Password","Vishal@123");
//		 map.put("productname", "ZARA COAT 3");
		 List<HashMap<String,String>>Data=getjsondataTomap(System.getProperty("user.dir")+"//src//test//java//Vishaltawateacademy//data//Purchaseorder.json");
		 return new Object[] [] {{Data.get(0)}};
		 
	 }	
}


