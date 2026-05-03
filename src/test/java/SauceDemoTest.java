import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import base.BaseTest;

public class SauceDemoTest extends BaseTest {

    @Test
    public void addToCartTest() {

        LoginPage login = new LoginPage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        // Login
        login.login("standard_user", "secret_sauce");

        // Add product
        product.addProduct();
        product.goToCart();

        // Verify
        String name = cart.getProductName();
        Assert.assertEquals(name, "Sauce Labs Backpk");

        System.out.println("Framework flow successful");
    }
}