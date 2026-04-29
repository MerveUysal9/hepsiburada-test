package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By cartItems =
            By.cssSelector(".cart-item");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart() {
        return driver.findElements(cartItems).size() > 0;
    }
}