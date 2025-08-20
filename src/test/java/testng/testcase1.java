package testng;

import org.testng.annotations.Test;

public class testcase1 {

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

}
