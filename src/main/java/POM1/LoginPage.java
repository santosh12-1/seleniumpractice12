package POM1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	@FindBy(id="UserName")
	WebElement uid;
	
	@FindBy(id="Password")
	WebElement pwd;
	
	

}
