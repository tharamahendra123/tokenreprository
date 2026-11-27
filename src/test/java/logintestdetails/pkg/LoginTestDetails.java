package logintestdetails.pkg;

import org.testng.annotations.Test;

import logintestenvdetails.pkg.LoginEnvDetails;
import logintestpagedetails.pkg.LoginPageDetails;
//import logintestpagedetails.pkg.LogoutPageDetails;
import logouttestdetails.pkg.LogoutPageDetailss;

public class LoginTestDetails extends LoginEnvDetails{
	@Test
	public void setup() throws InterruptedException {
		LoginPageDetails lp=new LoginPageDetails(driver);
		lp.setValues("student", "Password123");
		lp.login();
		Thread.sleep(2000);
		LogoutPageDetailss lg=new LogoutPageDetailss(driver);
		lg.logout();{
		System.out.println("thara");
	}
	}
}
