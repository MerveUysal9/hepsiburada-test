package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetailPage extends BasePage {
    private final By addToCartButton = By.id("addToCart");
    private final By goToCartButton = By.xpath("//button[text()='Sepete git']");

    public ProductDetailPage(WebDriver driver) { super(driver); }

    public boolean isAtProductDetailPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton)).isDisplayed();
    }

    public void addToCart() {
        safeClick(addToCartButton);
    }

    public void navigateToCart() {
        try { safeClick(goToCartButton); } catch (Exception e) {
            driver.get("https://www.hepsiburada.com/sepetim");
        }
    }
}