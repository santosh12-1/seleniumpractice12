package selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Window1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new EdgeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
driver.findElement(By.id("openwindow")).click();
Set<String> window = driver.getWindowHandles();
Iterator<String> windows = window.iterator();
String window1 = windows.next();
String window2 = windows.next();
driver.switchTo().window(window2);
String title= driver.getCurrentUrl();
System.out.println(title);
driver.switchTo().window(window1);
String title1= driver.getCurrentUrl();
System.out.println(title1);





	}

}
