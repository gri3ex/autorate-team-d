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
 * UI-тести Selenium WebDriver 4: валідація полів профілю користувача (TC-024, TC-025 зі Спринту 3; вимоги F-110, GUI-45).
 * Запуск: mvn test -DexcludedGroups=none -Dtest=ProfileUiTest
 * Автор: Черкасова Вікторія (Інженер з тестування)
 */
@Tag("ui")
@DisplayName("UI: валідація полів сторінки Profile (TC-024, TC-025)")
class ProfileUiTest {

    private static final String BASE_URL = "https://buggy.justtestit.org";

    private WebDriver driver;
    private WebDriverWait wait;

    private final By loginInput = By.name("login");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button.btn.btn-success");
    private final By profileLink = By.xpath("//a[contains(text(),'Profile')]");

    private final By ageInput = By.id("age");
    private final By phoneInput = By.id("phone");
    private final By saveButton = By.xpath("//button[normalize-space()='Save']");
    private final By successAlert = By.cssSelector("div.result.alert-success");

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,800");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void loginAndOpenProfile(String username, String password) {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginInput)).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
        wait.until(ExpectedConditions.elementToBeClickable(profileLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(ageInput));
    }

    @Test
    @Disabled("Demo-стенд видалив тестові акаунти (T3_dmitry_3). Для увімкнення потрібна динамічна реєстрація в @BeforeEach")
    @DisplayName("TC-024 (F-110, GUI-45): відмова у збереженні профілю при значенні Age = 121 (вище максимуму 120)")
    void ageAboveMaxRejected() {
        // Arrange (тестові дані з test-cases_new.xlsx -> TC-024; вимога F-110: Age 0..120)
        loginAndOpenProfile("T3_dmitry_3", "Passw0rd!3");
        WebElement ageField = driver.findElement(ageInput);
        ageField.clear();
        ageField.sendKeys("121");

        // Act
        driver.findElement(saveButton).click();
        driver.navigate().refresh();
        WebElement refreshedAgeField = wait.until(ExpectedConditions.visibilityOfElementLocated(ageInput));

        // Assert
        assertAll("Перевірка відхилення невалідного віку Age = 121 (F-110)",
                () -> assertTrue(driver.findElements(successAlert).isEmpty(),
                        "Повідомлення про успішне збереження профілю не повинно з'являтися"),
                () -> assertNotEquals("121", refreshedAgeField.getAttribute("value"),
                        "Значення Age = 121 не повинно зберігатися після оновлення сторінки")
        );
    }

    @Test
    @Disabled("Demo-стенд видалив тестові акаунти (T3_dmitry_3). Для увімкнення потрібна динамічна реєстрація в @BeforeEach")
    @DisplayName("TC-025 (F-110): відмова у збереженні профілю при значенні Phone без префікса +380")
    void phoneWithoutPrefixRejected() {
        // Arrange (тестові дані з test-cases_new.xlsx -> TC-025; вимога F-110: Phone +380 і 9 цифр)
        loginAndOpenProfile("T3_dmitry_3", "Passw0rd!3");
        WebElement phoneField = driver.findElement(phoneInput);
        phoneField.clear();
        phoneField.sendKeys("050123456");

        // Act
        driver.findElement(saveButton).click();
        driver.navigate().refresh();
        WebElement refreshedPhoneField = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput));

        // Assert
        assertAll("Перевірка відхилення номера телефону без префікса +380 (F-110)",
                () -> assertTrue(driver.findElements(successAlert).isEmpty(),
                        "Повідомлення про успішне збереження профілю не повинно з'являтися"),
                () -> assertNotEquals("050123456", refreshedPhoneField.getAttribute("value"),
                        "Телефон без префікса +380 не повинен зберігатися після оновлення сторінки")
        );
    }
}