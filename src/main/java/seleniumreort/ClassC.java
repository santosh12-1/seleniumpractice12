package seleniumreort;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ClassC {
	WebDriver driver;
	@BeforeClass
	public void test1()
	{
		Reporter.log(" open url", true);
		
	}
	@BeforeMethod
	public void test2()
	{
		
		
		driver = new EdgeDriver();
		driver.get("https://magnus.jalatechnologies.com/Account/Login");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test3()
	{
		driver.findElement(By.name("UserName")).sendKeys("training@jalaacademy.com");
		driver.findElement(By.name("Password")).sendKeys("jobprogram");
		driver.findElement(By.id("btnLogin")).click();
		
	}
	@Test(groups="sanity")
	public void test6()
	{
	Reporter.log("test6", true);
		
	}
	
	@Test
	public void test7()
	{
	Reporter.log("test7", true);
		
	}
	
	
	@AfterMethod
	public void test4() throws InterruptedException
	{
	
	
			String actualtitle = driver.getTitle();
			String expectedtitle = "Login";
			Assert.assertEquals(actualtitle, expectedtitle,"result is matching");
			Reporter.log(actualtitle,true);
		


	}
	@AfterClass
	public void test5() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.findElement(By.linkText("Logout")).click();
	}
	
	

}

