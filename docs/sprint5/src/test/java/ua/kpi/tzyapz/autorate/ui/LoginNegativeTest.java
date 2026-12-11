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

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UI-тест Selenium WebDriver 4: відмова у вході при невірному паролі (TC-011 зі Спринту 3; вимоги F-40, GUI-30, U-20).
 * Запуск: mvn test -DexcludedGroups=none -Dtest=LoginNegativeTest
 * Автор: Черкасова Вікторія (Інженер з тестування)
 */
@Tag("ui")
@DisplayName("UI: негативний сценарій входу в систему (TC-011)")
class LoginNegativeTest {

    private static final String BASE_URL = "https://buggy.justtestit.org";

    private WebDriver driver;
    private WebDriverWait wait;

    private final By loginInput = By.name("login");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button.btn.btn-success");
    private final By errorAlert = By.cssSelector("span.label-warning, .alert-danger, .alert-warning");
    private final By logoutButton = By.xpath("//button[contains(text(),'Logout')]");
    private final By profileLink = By.xpath("//a[contains(text(),'Profile')]");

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

    @Test
    @DisplayName("TC-011 (F-40, GUI-30, U-20): відмова у вході при введенні невірного пароля для існуючого логіна")
    void wrongPasswordShowsError() {
        // Arrange: існуючий користувач (створюється в тесті; T3_valid_user із кейсу міг бути видалений на demo)
        DemoUser user = DemoUser.register(driver, wait);
        String wrongPassword = "WrongPass9";
        driver.get(BASE_URL);

        WebElement loginField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginInput));
        loginField.clear();
        loginField.sendKeys(user.login);

        WebElement passwordField = driver.findElement(passwordInput);
        passwordField.clear();
        passwordField.sendKeys(wrongPassword);

        // Act
        driver.findElement(loginButton).click();

        // Assert
        WebElement errorElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorAlert));
        assertAll("Перевірка відмови у вході з невірним паролем (F-40, GUI-30, U-20)",
                () -> assertTrue(errorElement.getText().contains("Invalid username/password"),
                        "Очікується повідомлення «Invalid username/password», отримано: " + errorElement.getText()),
                () -> assertTrue(driver.findElements(logoutButton).isEmpty(),
                        "Кнопка Logout не повинна відображатися після невдалого входу"),
                () -> assertTrue(driver.findElements(profileLink).isEmpty(),
                        "Посилання Profile не повинно відображатися після невдалого входу")
        );
    }
}