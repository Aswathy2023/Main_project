package web_application;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Bill_payment {
	
	WebDriver driver;
	@FindBy(xpath = "//p[@class='iconCard__title']")WebElement recharges;
	@FindBy(xpath = "//input[@type='tel']")WebElement number;
	@FindBy(xpath = "//input[@name='operator']")WebElement operater;
	@FindBy(xpath = "//input[@name='circle']")WebElement circle;
	@FindBy(xpath = "//button[@type='submit']")WebElement continu;public Bill_payment(WebDriver driver) {
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}
	
	public void num() 
	{
		recharges.click();
		
	}
	
public void enter_no() 
{
	number.sendKeys("897654356");
 
}
public void click_button() 
{
	continu.click();
}
}
