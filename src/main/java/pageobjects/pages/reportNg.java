package pageobjects.pages;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class reportNg {

	public static ExtentReports getreports() {

		String path = System.getProperty("user,dir") + "\\reports\\testreports.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("webautomation results");
		reporter.config().setDocumentTitle("test results");

		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "pradeep");
		return extent;
	}
}
