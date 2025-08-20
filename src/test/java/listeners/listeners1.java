package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class listeners1 implements ITestListener{
	
	 public void onStart(ITestContext context) {
		 System.out.println("test execution started");
		 
	 }
	 
	 public void onTestStart(ITestResult Result) {
		 System.out.println("test  started");
		 
	 }
	 public void onTestSuccess(ITestResult Result) {
		 System.out.println("test execution sucess");
		 
	 }
	 public void onTestFailure(ITestResult Result) {
		 System.out.println("test execution fail");
		 
	 }
	 public void onTestSkipped(ITestResult Result) {
		 System.out.println("test execution skiped");
		 
	 }
	 public void onFinish(ITestContext context) {
		 System.out.println("test execution finish");
		 
	 }
}
