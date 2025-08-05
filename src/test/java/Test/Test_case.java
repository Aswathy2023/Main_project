package Test;
import org.testng.annotations.Test;
import Base.Base_main;
import web_application.Bill_payment;
import web_application.Calculater;
import web_application.Fixed_Deposit;
import web_application.Home;
import web_application.Insurance;
import web_application.Login;

public class Test_case extends Base_main{
	@Test
public void verification() {
		Home homobj=new Home(driver);
		homobj.logo();
		homobj.title();
		homobj.login();
		homobj.gold_rates();
		homobj.butt1();
		homobj.butt2();
		homobj.butt3();
		homobj.butt4();
		homobj.icons1();
		homobj.icons2();
		homobj.icons3();
		homobj.login();
	}
	@Test(priority = 2)
	public void register() {
		Login obj=new Login(driver);
		obj.mob_num();
		obj.reg();
		
	}
	@Test(priority = 3)
	public void bills() {
		Bill_payment obj1=new Bill_payment(driver);
		obj1.enter_no();
		obj1.click_button();
		obj1.num();
		
}
	@Test(priority = 4)
	public void deposit() {
		Fixed_Deposit obj2=new Fixed_Deposit(driver);
		obj2.mobileno();
		obj2.pin();
		obj2.button();
		obj2.button1();
		obj2.button2();
		obj2.button3();
		obj2.button4();
		obj2.button5();
		obj2.button6();
		obj2.button7();
}
	@Test(priority = 5)
	public void insurances() {
	Insurance obj3=new Insurance(driver);
		obj3.person_name("inika");
		obj3.submenu();
		obj3.email("aswathynik");
		obj3.insur();
		obj3.submission();
		
	}
	@Test(priority = 6)
	public void calcs() {
	Calculater obj4=new Calculater(driver);
	obj4.calculators();
	obj4.investment();
	obj4.options();
	obj4.page();
	obj4.title();
	}
	@Test
	public void end() {
		driver.close();
	}
	}
	
	