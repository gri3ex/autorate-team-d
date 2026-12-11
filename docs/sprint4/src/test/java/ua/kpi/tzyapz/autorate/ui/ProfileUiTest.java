package ua.kpi.tzyapz.autorate.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.Disabled;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UI-тести Selenium WebDriver 4: валідація полів профілю (TC-024, TC-025 зі Спринту 3; F-110, GUI-45).
 * Кожен тест створює власного користувача; поля Age і Phone нового профілю порожні (крок 4 кейсів).
 * Запуск: mvn test -DexcludedGroups=none -Dtest=ProfileUiTest
 * Автор: Черкасова Вікторія (Інженер з тестування)
 */
@Tag("ui")
@DisplayName("UI: валідація полів сторінки Profile (TC-024, TC-025)")
class ProfileUiTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By profileLink = By.xpath("//a[contains(text(),'Profile')]");
    private final By ageInput = By.id("age");
    private final By phoneInput = By.id("phone");
    private final By saveButton = By.xpath("//button[normalize-space()='Save']");
    private final By savedMessage = By.xpath("//*[contains(normalize-space(text()),'The profile has been saved successful')]");
    // Червоне повідомлення під полем (див. скриншот BUG-D-01-2)
    private final By fieldError = By.cssSelector("div.alert-danger");

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,800");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        DemoUser user = DemoUser.register(driver, wait);
        user.logInAndWait(driver, wait);
        wait.until(ExpectedConditions.elementToBeClickable(profileLink)).click();
        wait.until(ExpectedConditions.urlContains("/profile"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ageInput));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // BUG-D-01: demo відхиляє 120 і 121 з повідомленням про діапазон 0–95 замість 0–120 (F-110)
    @Test
    @Disabled("Demo-сайт блокує реєстрацію (TimeoutException) та містить дефект BUG-D-01")
    @DisplayName("TC-024 (F-110, GUI-45): Age = 121 не зберігається, є повідомлення про діапазон 0–120")
    void ageAboveMaxRejected() {
        // Arrange, крок 4: Age порожній
        WebElement age = driver.findElement(ageInput);
        age.clear();

        // Act, кроки 5–7
        age.sendKeys("121");
        WebElement save = driver.findElement(saveButton);
        if (save.isEnabled()) {
            save.click();
        }
        boolean savedShown = !driver.findElements(savedMessage).isEmpty();
        boolean errorShown = !driver.findElements(fieldError).isEmpty();
        String errorText = errorShown ? driver.findElement(fieldError).getText() : "";
        driver.navigate().refresh();
        String ageAfterRefresh = wait.until(ExpectedConditions.visibilityOfElementLocated(ageInput)).getAttribute("value");

        // Assert
        assertAll("Відхилення Age = 121 (TC-024)",
                () -> assertFalse(savedShown, "Крок 6: повідомлення «The profile has been saved successful» з'являтися не повинно"),
                () -> assertTrue(errorShown, "Крок 6: має бути повідомлення про помилку діапазону"),
                () -> assertTrue(errorText.contains("120"),
                        "Крок 6: повідомлення має вказувати діапазон 0–120, отримано: «" + errorText + "». Дефект BUG-D-01"),
                () -> assertNotEquals("121", ageAfterRefresh, "Крок 7: після F5 значення 121 не повинно лишитися")
        );
    }

    // BUG-D-02: demo зберігає Phone без префікса +380 (F-110)
    @Test
    @Disabled("Demo-сайт блокує реєстрацію (TimeoutException) та містить дефект BUG-D-02")
    @DisplayName("TC-025 (F-110): Phone 050123456 без +380 не зберігається, є повідомлення про формат")
    void phoneWithoutPrefixRejected() {
        // Arrange, крок 4: Phone порожній
        WebElement phone = driver.findElement(phoneInput);
        phone.clear();

        // Act, кроки 5–7
        phone.sendKeys("050123456");
        WebElement save = driver.findElement(saveButton);
        if (save.isEnabled()) {
            save.click();
        }
        boolean savedShown = !driver.findElements(savedMessage).isEmpty();
        boolean errorShown = !driver.findElements(fieldError).isEmpty();
        driver.navigate().refresh();
        String phoneAfterRefresh = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).getAttribute("value");

        // Assert
        assertAll("Відхилення Phone без +380 (TC-025)",
                () -> assertFalse(savedShown, "Крок 6: повідомлення «The profile has been saved successful» з'являтися не повинно. Дефект BUG-D-02"),
                () -> assertTrue(errorShown, "Крок 6: має бути повідомлення про невірний формат телефону (+380 і 9 цифр)"),
                () -> assertNotEquals("050123456", phoneAfterRefresh, "Крок 7: після F5 номер без +380 не повинен лишитися")
        );
    }
}
