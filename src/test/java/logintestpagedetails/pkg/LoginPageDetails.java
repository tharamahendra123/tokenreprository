package logintestpagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageDetails {
	WebDriver driver;
	
	@FindBy(name="username")
	WebElement username;
	@FindBy(name="password")
	WebElement password;
	@FindBy(id="submit")
	WebElement submit;

public LoginPageDetails(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);	
}
public void setValues(String un,String pswd) throws InterruptedException {
	username.clear();
	username.sendKeys(un);
	Thread.sleep(2000);
	password.clear();
	password.sendKeys(pswd);
}
public void login() {
	submit.click();
}
}

