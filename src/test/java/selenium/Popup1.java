package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Popup1 {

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
		driver.findElement(By.linkText("More")).click();   
		Thread.sleep(3000);
		driver.findElement(By.linkText("Popups")).click();  
		driver.findElement(By.name("alert")).click();
		Alert alert = driver.switchTo().alert();
		Thread.sleep(3000);
		alert.accept();
		driver.findElement(By.name("confirm")).click();
		Thread.sleep(3000);
		alert.dismiss();
				}
}