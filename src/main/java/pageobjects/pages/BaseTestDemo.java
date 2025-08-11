package pageobjects.pages;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.maven.surefire.shared.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;

public class BaseTestDemo {
	public static WebDriver driver;
	public loginpage login;
//browser createion
	public WebDriver getdrivers() throws Exception {
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\prash\\eclipse\\survey\\src\\main\\resources\\p.properties");
		Properties p = new Properties();

		p.load(fis);
		String browsername =System.getProperty("browser")!=null? System.getProperty("browser") :p.getProperty("browser");
		 
		if (browsername.contains("chrome")) {
			ChromeOptions options=new ChromeOptions();
			if(browsername.contains("headless")) {
            options.addArguments("headless");}
            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440,900));
		} else if (browsername.contains("firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		return driver;
	}

	public static String getscreenshots(String testcasename,WebDriver driver) throws Exception {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "\\reports\\" + testcasename + ".png");
		FileUtils.copyDirectory(source, file);
		return System.getProperty("user.dir") + "\\reports\\" + testcasename + ".png";

	}

	@BeforeMethod(alwaysRun = true)
	public loginpage landingpage() throws Exception {
		driver = getdrivers();
		login = new loginpage(driver);
		login.goTo();
		return login;
	}
}
