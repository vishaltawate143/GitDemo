package Vishaltawateacademy.abstration;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Vishaltawateacademy.pageobject.Cart;
import Vishaltawateacademy.pageobject.Orderpage;

public class Abstract  {
	WebDriver driver;
	public Abstract(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
	@FindBy(css="[routerlink*='cart']")
	WebElement cart;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement orderspage;
	
	
	
	By spinner = By.cssSelector(".ngx-spinner-overlay");
	
	
	public void waitForSpinnerToDisappear() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(
	        By.cssSelector(".ngx-spinner-overlay")
	    ));
	}
	
	
	
	public Cart getcart()
	{
		waitForSpinnerToDisappear();
	    waitForWebElementToAppear(cart);
		cart.click();
		Cart cart=new Cart(driver);
		return cart;
	}
	
	public Orderpage getorderpage()
	{
		orderspage.click();
		Orderpage orderPage = new Orderpage(driver);
		return orderPage;
	}
	public void Visibilityofelement(By Findby)
	{
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated((Findby)));
	}
	public void Invisibilityofelements(WebElement ele) throws InterruptedException
	{
//		Thread.sleep(3000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(ele));
				
	}
	
	public void waitForWebElementToAppear(WebElement findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(findBy));

	}

	

}
