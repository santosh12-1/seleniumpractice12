package seleniumreort;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Testng2<Webdriverwait> {
	WebDriver driver;
	@BeforeClass
	@Parameters("browser")
	public void openBrowser(String chromebrowser)
	{
		
		driver = new ChromeDriver();
		driver .manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	}
	@BeforeMethod
	public void openwindow()
	{
		driver.findElement(By.xpath("//button[normalize-space()='Open Window']")).click();
	}

	@Test
	public void multiplewindows()
	{
		Set<String> allwindows= driver.getWindowHandles();
		Iterator<String> it = allwindows.iterator();
		String parentwindow= it.next();
		String childwindow =it.next();
		driver.switchTo().window(childwindow);
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(10));
		w.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Get This Domain']")));
		driver.findElement(By.xpath("//a[normalize-space()='Get This Domain']")).click();
		driver.switchTo().window(parentwindow);
		
	}
	@AfterClass
	public void action1()
	{
		String text = driver.findElement(By.xpath("//legend[normalize-space()='Suggession Class Example']")).getText();
		Reporter.log(text, true);
		driver.quit();
	}
	@AfterMethod()
	public void close()
	{
		Actions a = new Actions(driver);
		a.doubleClick(driver.findElement(By.id("checkBoxOption1"))).perform();
		a.click(driver.findElement(By.id("checkBoxOption1"))).perform();
		a.contextClick(driver.findElement(By.id("checkBoxOption1"))).perform();
		a.sendKeys(driver.findElement(By.id("name")), "text").perform();	
	}
}
