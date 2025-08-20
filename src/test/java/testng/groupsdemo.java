package testng;

import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class groupsdemo {

	@Test(groups = {"unit","regration"})
	public void test1() 
	{
		System.out.println("test1");
	}
	@Test(groups = "unit")
	public void test2() 
	{
		System.out.println("test2");
	}
	@Test(groups = "regration")
	public void test3() 
	{
		System.out.println("test3");
	}
	
	@Test(groups = "unit")
	public void test4() 
	{
		System.out.println("test4");
	}
	
	

}
