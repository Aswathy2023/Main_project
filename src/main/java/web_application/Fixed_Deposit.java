package web_application;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Fixed_Deposit {
	WebDriver driver;	
@FindBy (xpath ="//input[@id='mobile_no']")WebElement mobnum;
@FindBy(xpath ="//input[@name='pincode']")WebElement pincode;
/*@FindBy(xpath ="//input[@name='pincode']")WebElement pincode;*/
@FindBy(xpath ="//div[@class='form__group mb-0']")WebElement invest;
@FindBy(xpath ="//a[@title='Overview']")WebElement overview;
@FindBy(xpath ="///a[@title='Features']")WebElement feature;
@FindBy(xpath ="//a[@title='FD Calculator']")WebElement fd_calc;
@FindBy(xpath ="////a[@title='How to Invest']")WebElement how_invest;
@FindBy(xpath ="//a[@title='Eligibility']")WebElement eligibility;
@FindBy(xpath ="//a[@title='Interest Rates']")WebElement rate;
@FindBy(xpath ="//a[@title='FAQs']")WebElement FAQ;

public Fixed_Deposit(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void mobileno() 
{
	mobnum.sendKeys("12348777");	
}
public void pin() 
{
	pincode.sendKeys("1234");	
}
public void button() 
{
invest.click();
}
public void button1() 
{
	overview.click();
}
public void button2() 
{
	feature.click();
}
public void button3() 
{
	fd_calc.click();
}
public void button4() 
{
	how_invest.click();
}
public void button5() 
{
	 eligibility.click();
}
public void button6() 
{
	rate.click();
}public void button7() 
{
	FAQ.click();
}
}
