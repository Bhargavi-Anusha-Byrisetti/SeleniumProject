package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By addToCart = By.id("add-to-cart-sauce-labs-backpack");
    By cart = By.className("shopping_cart_link");

    public void addProduct() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCart)).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cart)).click();
    }
}