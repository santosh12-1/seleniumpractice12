package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver = new EdgeDriver();
driver.get("https://magnus.jalatechnologies.com/#");
driver.manage().window().maximize();
driver .findElement(By.xpath("//input[@id = 'UserName']")).sendKeys("training@jalaacademy.com");
driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("jobprogram");
driver.findElement(By.xpath("//input[@name= 'RememberMe']")).click();
driver.findElement(By.xpath("//button[@id='btnLogin']")).click();
Thread.sleep(3000);
driver.findElement(By.linkText("Employee")).click();
driver.findElement(By.xpath("//a[contains(@href,'Create')]")).click();
Select country= new Select(driver.findElement(By.xpath("//select[@id='CountryId']")));
country.selectByVisibleText("India");
Select city= new Select(driver.findElement(By.id("CityId")));
city.selectByVisibleText("Hyderabad");
System.out.println(country.getFirstSelectedOption().getText());
WebElement firstoption = city.getFirstSelectedOption();
System.out.println(firstoption.getText());



	
	}

}
