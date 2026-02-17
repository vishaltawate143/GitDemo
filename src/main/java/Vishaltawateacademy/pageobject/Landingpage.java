package Vishaltawateacademy.pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Vishaltawateacademy.abstration.Abstract;

public class Landingpage extends Abstract{
	
	WebDriver driver;
	public Landingpage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement username;
	
	@FindBy(id="userPassword")
	WebElement passwordele;
	
	
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="div.toast-message")
	WebElement errorMessage;

	
	public ProductCatlog Loginpage(String email,String password)
	{
		username.sendKeys(email);
		passwordele.sendKeys(password);
		submit.click();
		ProductCatlog pc=new ProductCatlog(driver);
		return pc;
	}
	public void geturl()
	{
		driver.get("https://rahulshettyacademy.com/client/");
	}
	
	public String getErrorMessage() throws InterruptedException
	{
//		Invisibilityofelements(errorMessage);
//		return errorMessage.getText();
		
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		WebElement toast = wait.until(
//		        ExpectedConditions.presenceOfElementLocated(
//		            By.cssSelector(".ngx-toastr .toast-message")
//		        ));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		WebElement toast = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.cssSelector(".ngx-toastr .toast-message")
	            ));

	    return toast.getText();


	}
	
	
	

}
