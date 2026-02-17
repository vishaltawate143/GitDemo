package Vishaltawateacademy.pageobject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Vishaltawateacademy.abstration.Abstract;

public class Cart extends Abstract {
	WebDriver driver;
	
	
	@FindBy(css=".totalRow button")
	WebElement checkoutele;
	
	@FindBy(css=".cartWrap h3")
	private List<WebElement> cartproduct;

	public Cart(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
		
	
	
	
	public Boolean verifyproductDisplay(String productname) 
	{
	Boolean match=cartproduct.stream().anyMatch(product->product.getText().equalsIgnoreCase(productname));
	return match;
	}

	public Checkoutpage gotocheckout() 
	{
		System.out.println("CURRENT URL = " + driver.getCurrentUrl());
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//button[text()='Checkout']")
	    ));

	    // 2️⃣ Scroll checkout into view
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", checkoutele);

	    // 3️⃣ Wait until it becomes clickable
	    wait.until(ExpectedConditions.elementToBeClickable(checkoutele));
		checkoutele.click();
	    return new Checkoutpage(driver);
	}

	
	

}

