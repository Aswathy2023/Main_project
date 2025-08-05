package web_application;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Login {
WebDriver driver;			
	@FindBy(xpath  ="//input[@type='text']") WebElement mobile;
	@FindBy(xpath = "//button[@title='Continue']")WebElement continues;
	
	public Login(WebDriver driver) {
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}
	
	public void mob_num() 
	{
		mobile.sendKeys("6754329874");
		
	}
	
public void reg() 
{
	
 continues.click();
}

}
