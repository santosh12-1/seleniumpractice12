package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Autosuggestive {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("//input[contains(@placeholder,'Countries')]")).sendKeys("india");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li/div[text()='India']")).click();
		
	}

}
