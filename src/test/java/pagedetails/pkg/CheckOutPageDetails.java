package pagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPageDetails {
	 WebDriver driver;

	    @FindBy(id = "first-name")
	    WebElement firstName;

	    @FindBy(id = "last-name")
	    WebElement lastName;

	    @FindBy(id = "postal-code")
	    WebElement zipCode;

	    @FindBy(id = "continue")
	    WebElement continueButton;

	    @FindBy(id = "finish")
	    WebElement finishButton;

	    @FindBy(id = "back-to-products")
	    WebElement backHomeButton;

	    public CheckOutPageDetails(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void enterDetails(String fname, String lname, String zip) {
			driver.manage.timeout.implicitwait(Duration.ofseconds(10));
	        firstName.sendKeys(fname);
	        lastName.sendKeys(lname);
	        zipCode.sendKeys(zip);
	    }

	    public void clickContinue() {
	        continueButton.click();
	    }

	    public void clickFinish() {
	        finishButton.click();
	    }

	    public void backHome() {
	        backHomeButton.click();
	    }
}
