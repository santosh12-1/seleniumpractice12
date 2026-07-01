package selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;

public class Iframe2 {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		driver.get("https://magnus.jalatechnologies.com/Account/Login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='UserName']")).sendKeys("training@jalaacademy.com");
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("jobprogram");
		driver.findElement(By.xpath("//label[normalize-space()='Remember Me']")).click();	
		driver.findElement(By.xpath("//button[contains(text(),'Sign')]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[normalize-space()='More']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[normalize-space()='iFrames']")).click();
		driver.switchTo().frame(1);
		String text= driver.findElement(By.xpath("//span[@class='logo-lg font_20']/b")).getText();
		System.out.println(text);
		driver.switchTo().defaultContent();
		String text1= driver.findElement(By.xpath("//div[@class='pull-left info']/p[1]")).getText();
		System.out.println(text1);
		File source= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest= new File("D:\\selenium jar\\s.png");
		FileHandler.copy(source, dest);
		
		
		
	}

}
