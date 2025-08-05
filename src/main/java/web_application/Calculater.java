package web_application;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Calculater {
WebDriver driver;	
@FindBy(xpath = "//a[@id='main_nav_calculators']")WebElement calc;

@FindBy(xpath = "//a[@id='main_nav_calculators_investment_calculators']")WebElement invest;

@FindBy(xpath = "//a[text()='Others']")WebElement others;

@FindBy(xpath = "//h2[text()='Real Estate & Property Assessment']")WebElement scroll;



public Calculater(WebDriver driver) {

	this.driver=driver;

	PageFactory.initElements(driver, this);

	}

public void calculators() {

	Actions act=new Actions(driver);

	act.moveToElement(calc);

	act.build().perform();

}

public void investment() {

	invest.click();

}

public void options() {

	others.click();

}

public void page() {

	JavascriptExecutor js=(JavascriptExecutor)driver;

	js.executeScript("arguments[0]. ScrollIntoview();",scroll);

}


public String title() {

	return driver.getTitle();

	

}

}