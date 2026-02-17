package Vishaltawateacademy.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.testng.Assert;

import Vishaltawateacademy.abstration.Abstract;

public class Confirmationpage extends Abstract{
WebDriver driver;


	public Confirmationpage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	

	@FindBy(css=".hero-primary")
	WebElement Confirmationmessage;
	
	
	public String getconfirmation() {
		
		return Confirmationmessage.getText();	
		
//		}

}
}
