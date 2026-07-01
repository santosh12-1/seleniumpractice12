package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Frames1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new EdgeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
driver.switchTo().frame("courses-iframe");
driver.findElement(By.linkText("REGISTER")).click();
driver.switchTo().defaultContent();
driver.findElement(By.linkText("Open Tab")).click();
	}

}
