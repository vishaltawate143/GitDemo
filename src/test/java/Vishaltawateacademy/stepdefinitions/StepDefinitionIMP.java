package Vishaltawateacademy.stepdefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Vishaltawateacademy.pageobject.Cart;
import Vishaltawateacademy.pageobject.Checkoutpage;
import Vishaltawateacademy.pageobject.Confirmationpage;
import Vishaltawateacademy.pageobject.Landingpage;
import Vishaltawateacademy.pageobject.ProductCatlog;
import Vishaltawateacademy.testcomponent.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionIMP extends base{
	
	public Landingpage lp;
	public ProductCatlog pc ;
	public Confirmationpage confirmationpage;
	@Given("landed on ecommerce page")
	public void I_landed_on_Page() throws IOException
	{
		lp=launchapplication();
	}
	
	@Given("^logedin  with username(.+) and password (.+)$")
	public void logedin_with_username_and_password(String username,String Password)
	{
		pc=lp.Loginpage(username,Password);
	}
	  
	
	@When("^i added product (.+) to cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException
	{
		List<WebElement>Listofitem=pc.Listofitem();
		pc.prodct(productName);
	}
	@And("^checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName)
	{
		Cart cart=pc.getcart();
		Boolean match=cart.verifyproductDisplay(productName);
		Assert.assertTrue(match);
		Checkoutpage checkoutpage = cart.gotocheckout();
		checkoutpage.Selectcountry("India");
		 confirmationpage	=checkoutpage.submitorder();
	}
	@Then("{string} Message is display on Confirmationpage")
	public void Message_Display_confirmationPage (String string)
	{
//		String text=confirmationpage.getconfirmation();
//		Assert.assertTrue(text.equalsIgnoreCase(string));	
		String actualMessage = confirmationpage.getconfirmation();
		Assert.assertEquals(actualMessage, string);
		driver.close();
	}
	
	@Given("I landed on ecommerce page") 
	public void I_landed_on_ecommerce_page() throws IOException
	{
		lp=launchapplication();
	}
	 @When("logedin  with username and password ")
	public void logedin_with_username_and_password()
	{
		 ProductCatlog pc=lp.Loginpage("vishaltawate143@gmail.come","Vishal@123");
	}
	 
	@Then("{string} message is display") 
	public void message_is_display(String str1 ) throws InterruptedException
	{
		Assert.assertEquals(
			    lp.getErrorMessage().trim(),
			    str1);
		driver.close();
	}
}
