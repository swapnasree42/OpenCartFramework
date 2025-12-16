package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(css = "a[title='My Account']")
	WebElement myAccountMenu;
	
	@FindBy(xpath = "//a[text()='Register']")
	WebElement btnRegister;
	
	@FindBy(xpath = "//a[text()='Login']")
	WebElement btnLogin;
	
	public void clickMyAccount() {
		myAccountMenu.click();
	}
	
	public RegistrationPage clickRegister() {
		btnRegister.click();
		
		RegistrationPage registrationPage = new RegistrationPage(driver);
		return registrationPage;
	}
	
	public LoginPage clickLogin() {
		btnLogin.click();
		LoginPage loginPage = new LoginPage(driver);
		return loginPage;
	}
	

}
