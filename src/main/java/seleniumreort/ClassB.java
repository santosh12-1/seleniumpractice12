package seleniumreort;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ClassB {
	@Test(groups = "sanity")
	public void test5()
	{
		Reporter.log("Execute test5");
	}
	@Test
	public void test6()
	{
		Reporter.log("Execute test6");
	}

	@Test
	public void test7()
	{
		Reporter.log("Execute test7");
	}

	@Test
	public void test8()
	{
		Reporter.log("Execute test8");
	}
}
