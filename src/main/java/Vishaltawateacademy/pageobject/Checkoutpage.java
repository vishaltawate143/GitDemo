package Vishaltawateacademy.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Vishaltawateacademy.abstration.Abstract;

public class Checkoutpage extends Abstract {
	WebDriver driver;
	public Checkoutpage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this); 
	}
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(css=".action__submit")
	WebElement submit;
	
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement SelectIndia;
  
	By result=By.cssSelector(".ta-result");
	
	public void Selectcountry(String countryname)
	{
		
		Actions a=new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		a.sendKeys(country, countryname).build().perform();
		js.executeScript("window.scrollBy(0,1200)");
		SelectIndia.click();
		
	}
		
		public Confirmationpage submitorder()
		{
		submit.click();
		return new Confirmationpage(driver);
		}
		
	}

