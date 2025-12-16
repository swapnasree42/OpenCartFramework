package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.invoke.MutableCallSite;
import java.net.URL;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import com.google.common.io.Files;
import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger; //log4j

public class BaseTest {

	static public WebDriver driver;
	public Logger logger;
	public Properties properties;

	@BeforeClass(groups = { "sanity", "regression", "Master" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String browser) throws IOException

	{
		// loading properties file
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		properties = new Properties();
		properties.load(file);

		// loading log4j
		logger = LogManager.getLogger(this.getClass());// Log4j

		// If the Execution_env is remote(Selenium Grid)
		if (properties.getProperty("execution_env").equalsIgnoreCase("remote")) {
			MutableCapabilities options = new MutableCapabilities();

			if (os.equalsIgnoreCase("windows")) {
				options.setCapability("platformName", "Windows 11");
			} else if (os.equalsIgnoreCase("mac")) {
				options.setCapability("platformName", "MAC");
			} else {
				System.out.println("No matching OS");
				return;
			}

			switch (browser.toLowerCase()) {
			case "chrome":options = new ChromeOptions(); break;
			case "edge":options = new EdgeOptions(); break;
			default:System.out.println("No matching browser");return;
			}
			
			driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
			
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

			driver.get(properties.getProperty("url"));
			driver.manage().window().maximize();
			
		}

		// If the Execution_env is local
		if (properties.getProperty("execution_env").equalsIgnoreCase("local")) {
			
			// launching browser based on condition
			switch (browser.toLowerCase()) {
			case "chrome":driver = new ChromeDriver();break;
			case "edge":driver = new EdgeDriver();break;
			default:System.out.println("No matching browser..");return;
			}

			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

			driver.get(properties.getProperty("url"));
			driver.manage().window().maximize();
		}
	}

	@AfterClass(groups = { "sanity", "regression", "Master" })
	public void tearDown() {
		driver.quit();
	}

	public String randomString() {
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}

	public String randomNumber() {
		String generatedString = RandomStringUtils.randomNumeric(10);
		return generatedString;
	}

	public String randomAlphaNumeric() {
		String str = RandomStringUtils.randomAlphabetic(3);
		String num = RandomStringUtils.randomNumeric(3);

		return (str + "@" + num);
	}

	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "//screenshots//" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);

		// sourceFile.renameTo(targetFile);
		FileUtils.copyFile(sourceFile, targetFile);
		return targetFilePath;

	}

}
