package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseTest;

public class TC001_Account_RegistrationTest extends BaseTest {

	@Test(groups = {"Regression", "Master"})
	public void verify_account_registration() throws InterruptedException {
		try {

			logger.info("* * * * * * *Starting TC001_Account_RegistrationTest* * * * * * * ");

			HomePage homePage = new HomePage(driver);
			homePage.clickMyAccount();
			logger.info("Clicked on My Account Link");

			RegistrationPage registrationPage = homePage.clickRegister();
			logger.info("Clicked on Register Link");

			logger.info("Providing all the customer details...");
			registrationPage.setFirstName(randomString());
			registrationPage.setLastName(randomString());
			registrationPage.setEmail(randomString() + "@gmail.com");
			registrationPage.setTelephone(randomNumber());
			String password = randomAlphaNumeric();
			registrationPage.setPassword(password);
			registrationPage.setPasswordReConfirm(password);
			registrationPage.setPrivacyPolicy();
			registrationPage.clickContinue();

			logger.info("Validating the Confirmation Message");
			String confirmationMsg = registrationPage.getConfirmationMessage();
			if(confirmationMsg.equals("Your Account Has Been Created!")) {
				Assert.assertTrue(true);
				
			}else {
				logger.error("Test Failed");
				logger.debug("Debug logs..");
				Assert.assertTrue(false);
			}
			
		}catch (Exception e) {
			
			Assert.fail();
		}
		
		logger.info("* * * * * * *Ending TC001_Account_RegistrationTest* * * * * * * ");

	}

}
