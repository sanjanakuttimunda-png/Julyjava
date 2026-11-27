package envdetails.pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class EnvDetails {
	public WebDriver driver;
	String url="https://www.saucedemo.com";
	
	@BeforeClass
	public void preProcessor() {
		
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	}
	
	@AfterClass
	public void postProcessor() {
		driver.close();
	}

}
