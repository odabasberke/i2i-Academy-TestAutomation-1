import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WebUITest {

    @Test
    public void testSuccessfulLogin() {
        // WebDriver'ı başlat
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // E-ticaret demo sitesine git
            driver.get("https://www.saucedemo.com/");

            // Locator'lar yardımıyla öğeleri bul ve bilgileri doldur
            WebElement usernameField = driver.findElement(By.id("user-name"));
            WebElement passwordField = driver.findElement(By.id("password"));
            WebElement loginButton = driver.findElement(By.id("login-button"));

            usernameField.sendKeys("standard_user");
            passwordField.sendKeys("secret_sauce");
            loginButton.click();

            // Assertion: Giriş başarılı oldu mu? (Ürünler sayfası açıldı mı?)
            WebElement productsTitle = driver.findElement(By.className("title"));
            assertTrue(productsTitle.getText().contains("Products"));

        } finally {
            // Test bitiminde tarayıcıyı kapat
            driver.quit();
        }
    }
}