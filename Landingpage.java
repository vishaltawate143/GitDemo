package Vishaltawateacademy.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landingpage {
	
	WebDriver driver;
	public Landingpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement username;
	
	@FindBy(id="userPassword")
	WebElement passwordele;
	
	@FindBy(id="login")
	WebElement Login;
	
	public void Loginpage(String email,String password)
	{
		username.sendKeys(email);
		passwordele.sendKeys(password);
		Login.click();
	}
	public void geturl()
	{
		driver.get("https://rahulshettyacademy.com/client/");
	}
	

}
