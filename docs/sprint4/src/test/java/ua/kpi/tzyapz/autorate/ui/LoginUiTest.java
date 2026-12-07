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
 * UI-тест Selenium WebDriver 4: перевірка форми входу (TC-010).
 * Автор: Керівник тестування (Андрій).
 */
@Tag("ui")
@DisplayName("UI: перевірка форми входу (TC-010, GUI-10)")
class LoginUiTest {

    private static final String BASE_URL = "https://buggy.justtestit.org";
    private WebDriver driver;
    private WebDriverWait wait;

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
    @DisplayName("TC-010 (GUI-10, F-40): відображення полів входу на головній сторінці")
    void loginFormIsDisplayed() {
        // arrange
        driver.get(BASE_URL);

        // act
        WebElement loginField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("login")));
        WebElement passwordField = driver.findElement(By.name("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button.btn.btn-success"));

        // assert
        assertAll("Перевірка елементів верхньої панелі (GUI-10)",
                () -> assertTrue(loginField.isDisplayed(), "Поле Login має бути видимим"),
                () -> assertTrue(passwordField.isDisplayed(), "Поле Password має бути видимим"),
                () -> assertTrue(loginButton.isDisplayed(), "Кнопка Login має бути видимою")
        );
    }
}