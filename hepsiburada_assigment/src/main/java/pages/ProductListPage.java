package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductListPage extends BasePage {
    private final By products = By.cssSelector("li.productListContent-item");
    private final By firstFilter = By.xpath("(//div[@class='sct-content']//input)[1]");

    public ProductListPage(WebDriver driver) { super(driver); }

    public void applyFilter() {
        WebElement firstProduct = driver.findElement(products); // Eski ürünü referans al
        
        WebElement filter = wait.until(ExpectedConditions.presenceOfElementLocated(firstFilter));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", filter);

        // 🔥 THREAD.SLEEP YERİNE: Eski ürünün listeden kaybolup yenilerinin gelmesini bekle
        wait.until(ExpectedConditions.stalenessOf(firstProduct)); 
        wait.until(ExpectedConditions.visibilityOfElementLocated(products));
    }

    public void selectFirstProduct() {
        WebElement firstProd = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(products)).get(0);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProd);
    }
}