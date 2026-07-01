package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class table1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver= new EdgeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
Select dropdown = new Select(driver.findElement(By.name("dropdown-class-example")));
List<WebElement> list1 = dropdown.getOptions();
for(WebElement list:list1)
{
	if(list.getText().equalsIgnoreCase("option2"))
	{
		list.click();
	}
}


	}

}
