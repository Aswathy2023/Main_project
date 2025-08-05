package web_application;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Insurance{
	
	WebDriver driver;
	@FindBy(xpath = "//p[@class='iconCard__title']")WebElement insurances;
	@FindBy(xpath = "//input[@type='tel']")WebElement hospital;
	@FindBy(xpath = "//input[@name='operator']")WebElement name;
	@FindBy(xpath = "//input[@name='circle']")WebElement mob_number;
	@FindBy(xpath = "//button[@type='submit']")WebElement dob;
	@FindBy(xpath = "//button[@type='submit']")WebElement email_id;
	@FindBy(xpath = "//button[@type='submit']")WebElement submit;

public Insurance(WebDriver driver) {
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}
	
	public void insur() 
	{
		insurances.click();
		
	}
	public void submenu() 
	{
		hospital.click();
		
	}
	
public void person_name(String names) 
{
	name.sendKeys(names);
 
}
public void tel() 
{
	mob_number.sendKeys("89765444");
 
}
public void email(String mail) 
{
	email_id.sendKeys(mail);
 
}

public void submission() 
{
	submit.click();
}
}
