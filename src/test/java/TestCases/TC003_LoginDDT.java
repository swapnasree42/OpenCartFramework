package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTest;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseTest{

	@Test(dataProvider = "LoginTestData", dataProviderClass = DataProviders.class, groups = {"DataDriven"})
	public void verify_LoginDDT(String email, String password, String expResult) throws InterruptedException {

		logger.info("* * * * * Starting TC003_LoginDDT * * * * *");

		try {
			//System.out.println(email +" "+password +" "+expResult);
		HomePage homePage = new HomePage(driver);
		homePage.clickMyAccount();
		LoginPage loginPage = homePage.clickLogin();
		loginPage.setEmail(email);
		loginPage.setPassword(password);
		MyAccountPage myAccountPage = loginPage.clickLogin();
		
		boolean myAccountStatus = myAccountPage.isMyAccountPageExists();
		//Assert.assertTrue(myAccountStatus);
		//System.out.println(myAccountStatus);
		
		if(expResult.equalsIgnoreCase("Valid")){
			if(myAccountStatus == true) {
				homePage.clickMyAccount();
				myAccountPage.clickLogout();
				Assert.assertTrue(true);
			}else {
				Assert.assertTrue(false);
			}
		}
		
		if(expResult.equalsIgnoreCase("Invalid")) {
			if(myAccountStatus == true) {
				homePage.clickMyAccount();
				myAccountPage.clickLogout();
				Assert.assertTrue(false);
			}else {
				Assert.assertTrue(true);
			}
		}
		
		}catch (Exception e) {
			Assert.fail("An exception occurred: " + e.getMessage());
		}
		
		logger.info("* * * * * Ending TC002_LoginTest * * * * *");
	}
}
