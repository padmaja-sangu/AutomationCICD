package rahulshettyacademy.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	public static  ExtentReports getReportObject() {
		String path = System.getProperty("user.dir")+ "\\reports\\index.html";
		//ExtentReports, ExtentSparkReporter - 2 classes we need to remember
		//ExtentSparkReporter - creates an HTML file and do some configurations
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Padmaja");
		return extent;
	}

}
