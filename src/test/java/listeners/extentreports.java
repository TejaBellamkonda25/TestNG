package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class extentreports implements ITestListener{
	public ExtentSparkReporter SparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	
	public void onStart(ITestContext context) {
		SparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myreports.html");
	     
		SparkReporter.config().setDocumentTitle("Automation Reports");
		SparkReporter.config().setReportName("Functional Testing");
		SparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(SparkReporter);
		
		
		extent.setSystemInfo("Computer name", "Local Host");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester name", "Teja Patel");
	    extent.setSystemInfo("OS", "Windows10");
        extent.setSystemInfo("Browser", "Chrome");
		
	}
	
	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.PASS, "Testcase passed is:"+result.getName());
		
	}
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Testcase failed is:"+result.getName());
		test.log(Status.FAIL, "Testcase failed cause is:"+result.getThrowable());
		
	}
	
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.SKIP, "Testcase Skipped is:"+result.getName());
		
	}
	
	public void onFinish(ITestContext context) {
		extent.flush();
	}
		
	
	

}