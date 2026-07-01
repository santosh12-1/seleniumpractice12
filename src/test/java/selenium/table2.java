package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class table2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver= new EdgeDriver();
driver.manage().window().maximize();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
WebElement table = driver.findElement(By.id("product"));
List<WebElement> rows = table.findElements(By.tagName("tr"));
for(int i =1;i<rows.size();i++)
	{
	
	List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
	if(cols.get(0).getText().equalsIgnoreCase("ivory"))
	{
		String text = cols.get(2).getText();
		System.out.println(text);
	}
	}}


	}


