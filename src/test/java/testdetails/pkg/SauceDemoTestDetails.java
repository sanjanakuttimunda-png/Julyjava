package testdetails.pkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import envdetails.pkg.EnvDetails;
import pagedetails.pkg.CartPageDetails;
import pagedetails.pkg.CheckOutPageDetails;
import pagedetails.pkg.HomePageDetails;
import pagedetails.pkg.LoginPageDetails;

public class SauceDemoTestDetails extends EnvDetails {
	
	 @Test
	    public void purchaseProductTest() throws InterruptedException {

	        // 1. Login
	        LoginPageDetails login = new LoginPageDetails(driver);

	        login.login("standard_user", "secret_sauce");
	        Thread.sleep(3000);

	        // 2. Title Verification
	        String actual = driver.getTitle();

	        String expected = "Swag Labs";

	        Assert.assertEquals(actual, expected);
	        System.out.println(actual);
	        Thread.sleep(3000);

	        // 3 & 4. Add Two Products
	        HomePageDetails home = new HomePageDetails(driver);

	        home.addProducts();

	        home.openCart();
	        Thread.sleep(3000);

	        // 5. Remove One Product
	        CartPageDetails cart = new CartPageDetails(driver);

	        cart.removeItem();
	        Thread.sleep(3000);

	        // 6. Checkout
	        cart.checkout();
	        Thread.sleep(3000);

	        // 7. Enter Details
	        CheckOutPageDetails checkout = new CheckOutPageDetails(driver);

	        checkout.enterDetails("Sanjana", "KS", "673591");
	        Thread.sleep(3000);

	        // 8. Continue
	        checkout.clickContinue();
	        Thread.sleep(3000);

	        // 9. Finish
	        checkout.clickFinish();
	        Thread.sleep(3000);

	        // 10. Back Home
	        checkout.backHome();
	        Thread.sleep(3000);

	        System.out.println("Test Completed Successfully");
	    }

}
