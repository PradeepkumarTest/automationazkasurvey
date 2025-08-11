package pageobjects.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import servey.abstractcomponents.Abstarctcomponents;

public class personaldetailspage extends Abstarctcomponents{
 public WebDriver driver;
	public personaldetailspage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

}
