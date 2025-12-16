package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//h2[text()='My Account']")
	WebElement msgMyAccount;
	
	@FindBy(xpath = "//a[text()='Logout']")
	WebElement linkLogout;
	
	
	public boolean isMyAccountPageExists() {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOf(msgMyAccount));
			return msgMyAccount.isDisplayed();
		}catch (Exception e) {
			System.out.println("ERROR in MyAccountPageExists(): " + e.getMessage());
			return false;
		}
		
	}
	
	public void clickLogout() {
		linkLogout.click();
	}
	
	

}
