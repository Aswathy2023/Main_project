package web_application;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
WebDriver driver;

@FindBy(xpath = "//img[@id='shriram_finance']")WebElement image;
@FindBy(xpath ="//a[@title='Register / Login']")WebElement register;
@FindBy(xpath ="//div[@id='topnavpricelist']")WebElement gold_rate;
@FindBy(xpath ="//a[@title='Fixed Deposit']")WebElement fixed;
@FindBy(xpath ="//a[@title='Fixed Investment Plan']")WebElement fd_plan;
@FindBy(xpath ="//a[@title='Digital Silver']")WebElement digital;
@FindBy(xpath ="//a[@title='View All']")WebElement view;
@FindBy(xpath ="////a[@title='Locator']")WebElement locater;
@FindBy(xpath ="////a[@id='floating_icon_faqs']")WebElement faq;
@FindBy(xpath ="////a[@title='Free Credit Score']")WebElement credit;
@FindBy(xpath ="////a[@title='Calculator'")WebElement calculater;
public Home(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

public boolean logo() {
	return image.isDisplayed();
}
public String title() {
	return driver.getTitle();
}
public void login() {
	

	register.click();
}
public void gold_rates() {
	gold_rate.click();
	
	}
public void butt1() {
	fixed.click();
}
public void butt2() {
	fd_plan.click();
}
public void butt3() {
	 digital.click();
}
public void butt4() {
	 view.click();
}
public void icons1() {
	locater.click();
}
public void icons2() {
	faq.click();
}
public void icons3() {
	credit.click();
}
public void icons4() {
	calculater.click();
}

}
 