package pagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageDetails {

	WebDriver driver;

    @FindBy(xpath = "//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button")
    WebElement backpack;

    @FindBy(xpath = "//div[text()='Sauce Labs Bike Light']/ancestor::div[@class='inventory_item']//button")
    WebElement bikeLight;

    @FindBy(className = "shopping_cart_link")
    WebElement cart;

    public HomePageDetails(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addProducts() {
        backpack.click();
        bikeLight.click();
    }

    public void openCart() {
        cart.click();
    }
}
