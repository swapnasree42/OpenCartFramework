package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage{

	public RegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(id = "input-firstname")
	WebElement txtFirstName;
	
	@FindBy(css = "[name='lastname']")
	WebElement txtLastName;
	
	@FindBy(css = "#input-email")
	WebElement txtEmail;

	@FindBy(id = "input-telephone")
	WebElement txtTelephone;
	
	@FindBy(xpath = "//input[@type='password']")
	WebElement txtPassword;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Confirm')]")
	WebElement txtPasswordReConfirm;
	
	@FindBy(name = "agree")
	WebElement chkPrivacyPolicy;
	
	@FindBy(css = "[value='Continue']")
	WebElement btnContinue;
	
	@FindBy(css = "#content h1")
	WebElement msgConfirmation;
	
	
	public void setFirstName(String firstName) {
		txtFirstName.sendKeys(firstName);
	}
	
	public void setLastName(String lastName) {
		txtLastName.sendKeys(lastName);
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void setTelephone(String telephone) {
		txtTelephone.sendKeys(telephone);
	}
	
	public void setPassword(String password) {
		txtPassword.sendKeys(password);
	}
	
	public void setPasswordReConfirm(String passwordReConfirm) {
		txtPasswordReConfirm.sendKeys(passwordReConfirm);
	}
	
	public void setPrivacyPolicy() {
		chkPrivacyPolicy.click();
	}
	
	public void clickContinue() {
		btnContinue.click();
	}
	
	
	public String getConfirmationMessage() {
		try {
			return (msgConfirmation.getText());
		}catch (Exception e) {
			return (e.getMessage());
		}
		
	}
}
