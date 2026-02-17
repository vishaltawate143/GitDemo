package Vishaltawateacademy.pageobject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Vishaltawateacademy.abstration.Abstract;

public class Orderpage extends Abstract {
	WebDriver driver;
	
	@FindBy(css = ".cartWrap")
	WebElement cartContainer;

	
	@FindBy(css=".totalRow button")
	WebElement checkoutele;
	@FindBy(css=".cartWrap h3")
	private List<WebElement> cartproduct;

	@FindBy(css="tr td:nth-child(3)")
	private List<WebElement> orders;
	
	
	public Orderpage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
		
	
	
	
	public Boolean verifyorderDisplay(String productname) 
	{
	Boolean match=orders.stream().anyMatch(product->product.getText().equalsIgnoreCase(productname));
	return match;
	}
	
	public void waitForUrlToContain(String text) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.urlContains(text));
	}


	public Checkoutpage gotocheckout() 
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1600)");
	    checkoutele.click();
	    return new Checkoutpage(driver);
	}

	
	

}

