package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.Collections; // Bunu eklemeyi unutma

public class DriverFactory {

private static WebDriver driver;

public static WebDriver getDriver() {
if (driver == null) {
WebDriverManager.chromedriver().setup();

ChromeOptions options = new ChromeOptions();
options.addArguments("--disable-notifications");

// --- KRİTİK EKLEMELER ---
// 1. Bot korumasını aşmak için 'otomasyon' bayrağını gizler
options.addArguments("--disable-blink-features=AutomationControlled");

// 2. "Chrome test yazılımı tarafından kontrol ediliyor" uyarısını kaldırır
options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
options.setExperimentalOption("useAutomationExtension", false);

// 3. Gerçek bir kullanıcı gibi davranmak için User-Agent (isteğe bağlı ama önerilir)
options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
// ------------------------

driver = new ChromeDriver(options);
driver.manage().window().maximize();

// Implicit wait'i çok yüksek tutma, Explicit Wait (WebDriverWait) kullanacağız
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
return driver;
}

public static void quitDriver() {
if (driver != null) {
driver.quit();
driver = null;
}
}
}