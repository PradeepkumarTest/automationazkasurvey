package pageobjects.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import servey.abstractcomponents.Abstarctcomponents;

public class loginpage extends Abstarctcomponents {
	public WebDriver driver;

	public loginpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="[placeholder='Enter Username']")
	WebElement Enterusername;
	@FindBy(css="[placeholder='Enter Password']")
	WebElement Enterpassword;
	@FindBy(xpath="//button[@type='submit']")
	WebElement submit;
	public personaldetailspage landingpage(String username,String passwrod) {
		Enterusername.sendKeys(username);
		Enterpassword.sendKeys(passwrod);
		submit.click();
		personaldetailspage personaldetails=new personaldetailspage(driver);
		return personaldetails;
	}
	public  void goTo() {
		driver.get("https://azkasurvey.com/");
		
	}
}
