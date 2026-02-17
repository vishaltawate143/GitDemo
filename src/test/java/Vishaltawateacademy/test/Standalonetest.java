package Vishaltawateacademy.test;

import java.io.IOException;
import java.time.Duration;
import java.util.List;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Vishaltawateacademy.pageobject.Cart;
import Vishaltawateacademy.pageobject.Checkoutpage;
import Vishaltawateacademy.pageobject.Confirmationpage;
import Vishaltawateacademy.pageobject.Landingpage;
import Vishaltawateacademy.pageobject.ProductCatlog;
import Vishaltawateacademy.testcomponent.base;

public class Standalonetest extends base {


@Test
public void Submitordertest() throws IOException, InterruptedException {
		//ABC
		String productname="ZARA COAT 3";
		ProductCatlog pc=lp.Loginpage("vishaltawate143@gmail.com","Vishal@123");
		List<WebElement>Listofitem=pc.Listofitem();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1200)");
		pc.prodct(productname);
		Thread.sleep(2000);
		Cart cart=pc.getcart();
		Thread.sleep(2000);
		Boolean match=cart.verifyproductDisplay(productname);
		Assert.assertTrue(match);
		Checkoutpage checkoutpage = cart.gotocheckout();
		checkoutpage.Selectcountry("India");
		Confirmationpage confirmationpage	=checkoutpage.submitorder();
		String text=confirmationpage.getconfirmation();
		Assert.assertTrue(text.equalsIgnoreCase("THANKYOU FOR THE ORDER."));		
	}
}


