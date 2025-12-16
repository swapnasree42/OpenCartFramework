package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTest;

public class TC002_LoginTest extends BaseTest {

	@Test(groups = {"Sanity", "Regression", "Master"})
	public void verify_Login() throws InterruptedException {

		logger.info("* * * * * Starting TC002_LoginTest * * * * *");

		try {
		HomePage homePage = new HomePage(driver);
		homePage.clickMyAccount();
		logger.info("Clicked on MyAccount");

		LoginPage loginPage = homePage.clickLogin();
		logger.info("Clicked on Login");

		loginPage.setEmail(properties.getProperty("email"));
		loginPage.setPassword(properties.getProperty("password"));
		logger.info("Entered Email and Password");
		MyAccountPage myAccountPage = loginPage.clickLogin();
		logger.info("Clicked on Login");
		
		boolean myAccountStatus = myAccountPage.isMyAccountPageExists();
		Assert.assertEquals(myAccountStatus, true, "Validation Failed");
		homePage.clickMyAccount();
		myAccountPage.clickLogout();
		}catch (Exception e) {
			Assert.fail();
		}
		logger.info("* * * * * Ending TC002_LoginTest * * * * *");

	}

}
