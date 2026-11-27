package pagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPageDetails {
	WebDriver driver;

    @FindBy(id = "remove-sauce-labs-backpack")
    WebElement removeProduct;

    @FindBy(id = "checkout")
    WebElement checkoutButton;

    public CartPageDetails(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void removeItem() {
        removeProduct.click();
    }

    public void checkout() {
        checkoutButton.click();
    }

}
