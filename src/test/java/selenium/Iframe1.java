package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Iframe1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver= new EdgeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
driver.switchTo().frame("courses-iframe");
String text2= driver.findElement(By.xpath("//li[text()= ' contact@rahulshettyacademy.com']")).getText();
System.out.println(text2);
driver.findElement(By.xpath("(//a[@class='theme-btn'])[1]")).click();
String text = driver.findElement(By.xpath("(//a[@class='theme-btn'])[1]")).getText();
System.out.println(text);


	}

}
