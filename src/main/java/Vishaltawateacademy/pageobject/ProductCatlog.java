package Vishaltawateacademy.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Vishaltawateacademy.abstration.Abstract;

public class ProductCatlog extends Abstract {
	
	WebDriver driver;
	public ProductCatlog(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css=".mb-3" )
	List<WebElement> Listofitem1;
	
	@FindBy(css=".ng-animating")
	WebElement animating;
	By products=By.cssSelector(".mb-3");
	By addtocard=By.cssSelector(".card-body button:last-child");
	By Toastmethod=By.cssSelector("#toast-container");
	public List<WebElement> Listofitem()
	{
		Visibilityofelement(products);
		return Listofitem1;
	}
	
	public WebElement loopofproduct(String productname)
	{
		WebElement prod=Listofitem().stream().filter(a->a.findElement(By.cssSelector("b")).getText()
				.equals(productname)).findFirst().orElse(null);
		return prod;
	}
	public void prodct(String productname) throws InterruptedException
	{
		WebElement prod=loopofproduct(productname);
		prod.findElement(addtocard).click();
		Visibilityofelement(Toastmethod);
		Invisibilityofelements(animating);
	}
		

}
	
	

	
	