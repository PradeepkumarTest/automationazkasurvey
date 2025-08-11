package survey.Tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageobjects.pages.BaseTestDemo;
import pageobjects.pages.loginpage;
import pageobjects.pages.personaldetailspage;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class electionsurveyyTest extends BaseTestDemo {
  @Test
  public void fuck() throws Exception {
	  //username:pradeep@azkasurvey.com,password:UqARXDwQ
	  
	 
  }
  @BeforeMethod
  public void beforeMethod() {
  }

  @AfterMethod
  public void afterMethod() {
	  if (driver != null) {
          driver.quit(); // safer than .close() for full cleanup
      }
  }

  @BeforeClass
  public void beforeClass() {
  }

  @AfterClass
  public void afterClass() {
  }

  @BeforeTest
  public void beforeTest() {
  }

  @AfterTest
  public void afterTest() {
  }

  @BeforeSuite
  public void beforeSuite() throws Exception {
	  //driver=getdrivers();
  }

  @AfterSuite
  public void afterSuite() {
  }

}
