package logintestpagedetails.pkg;

//import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPageDetails {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")
	WebElement btn;
	
	public LogoutPageDetails(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void logout() throws InterruptedException {
		btn.click();
		Thread.sleep(2000);
	}

}
