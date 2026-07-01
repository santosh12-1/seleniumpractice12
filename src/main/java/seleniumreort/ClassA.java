package seleniumreort;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ClassA {
	
@Test(groups = "regression")
public void test1()
{
	Reporter.log("Execute test1");
	Assert.fail();
}
@Test
public void test2()
{
	Reporter.log("Execute test2");

}

@Test(priority=-1)
public void test3()
{
	Reporter.log("Execute test3");
}

@Test(priority=-2)
public void test4()
{
	Reporter.log("Execute test4");
}


}
