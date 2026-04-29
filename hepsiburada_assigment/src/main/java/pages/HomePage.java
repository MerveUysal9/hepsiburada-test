package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    private final By searchBox = By.cssSelector("input[placeholder*='Ürün, kategori veya marka ara']");
    private final By cookieBtn = By.id("onetrust-accept-btn-handler");
    private final By searchResultSummary = By.className("searchResultSummaryBar-mainText");

    public HomePage(WebDriver driver) { super(driver); }

    public void searchProduct(String text) {
        try { wait.until(ExpectedConditions.elementToBeClickable(cookieBtn)).click(); } catch (Exception ignored) {}
        safeType(searchBox, text);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }

    public boolean areSearchResultsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchResultSummary)).isDisplayed();
    }
}