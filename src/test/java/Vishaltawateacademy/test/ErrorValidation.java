package Vishaltawateacademy.test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;



import Vishaltawateacademy.pageobject.Cart;
import Vishaltawateacademy.pageobject.Checkoutpage;
import Vishaltawateacademy.pageobject.Confirmationpage;
import Vishaltawateacademy.pageobject.Landingpage;
import Vishaltawateacademy.pageobject.ProductCatlog;
import Vishaltawateacademy.testcomponent.Retry;
import Vishaltawateacademy.testcomponent.base;

public class ErrorValidation extends base {


@Test (groups={"errorhandling"},retryAnalyzer = Retry.class)
public void Submitordertest1() throws IOException, InterruptedException {
//		String productname="ZARA COAT 3";
		ProductCatlog pc=lp.Loginpage("vishaltawate143@gmail.come","Vishal@123");
//		Assert.assertEquals("Incorrect email or password.",lp.getErrorMessage());
		Assert.assertEquals(
			    lp.getErrorMessage().trim(),
			    "Incorrect email or password."
			);		
}
		
	@Test(retryAnalyzer = Retry.class)
		public void ProductErrorValidation() throws InterruptedException
		{
		String productname="ZARA COAT 3";
		ProductCatlog pc=lp.Loginpage("vishaltawate143@gmail.com","Vishal@123");
		List<WebElement>Listofitem=pc.Listofitem();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		pc.prodct(productname);
		Cart cart=pc.getcart();
		js.executeScript("window.scrollBy(0,1200)");
		Boolean match=cart.verifyproductDisplay(productname);
		Assert.assertTrue(match);
		Checkoutpage checkoutpage = cart.gotocheckout();
		checkoutpage.Selectcountry("India");
		Confirmationpage confirmationpage	=checkoutpage.submitorder();
		String text=confirmationpage.getconfirmation();
		Assert.assertTrue(text.equalsIgnoreCase("THANKYOU FOR THE ORDER."));		
	}
}


