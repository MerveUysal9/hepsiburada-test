package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class HepsiburadaTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hepsiburada.com");
    }

    @Test
    public void enhancerAssignmentTest() {
        HomePage homePage = new HomePage(driver);
        ProductListPage productListPage = new ProductListPage(driver);
        ProductDetailPage productDetailPage = new ProductDetailPage(driver);
        CartPage cartPage = new CartPage(driver);

        // 1-2. Arama
        homePage.searchProduct("laptop");

        // 3. Verify Search Results
        Assert.assertTrue(homePage.areSearchResultsDisplayed(), "Arama sonuçları görüntülenemedi!");

        // 4-5. Filtrele ve Doğrula
        productListPage.applyFilter();
        
        // 6. Ürün Seç
        productListPage.selectFirstProduct();
        productListPage.switchToNewTab();

        // 7. Verify Product Detail Page
        Assert.assertTrue(productDetailPage.isAtProductDetailPage(), "Ürün detay sayfası açılmadı!");

        // 8-9. Sepete Ekle ve Sepete Git
        productDetailPage.addToCart();
        productDetailPage.navigateToCart();

        // 10. Verify Product in Cart
        Assert.assertTrue(cartPage.isProductInCart(), "Ürün sepette bulunamadı!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) { driver.quit(); }
    }
}