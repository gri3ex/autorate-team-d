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
 * UI-тест Selenium WebDriver 4: успішний вхід (TC-010 зі Спринту 3; вимоги F-40, GUI-10, GUI-30).
 * Тест виконує кроки 1–5 кейсу: поля входу на головній, введення даних, вхід, вихід.
 * Запуск: mvn test -DexcludedGroups=none -Dtest=LoginUiTest
 * Автор: Керівник тестування (Андрій)
 */
@Tag("ui")
@DisplayName("UI: успішний вхід зареєстрованого користувача (TC-010)")
class LoginUiTest {

    private static final String BASE_URL = DemoUser.BASE_URL;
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
    @Disabled("Demo-сайт блокує реєстрацію нових користувачів (TimeoutException)")
    @DisplayName("TC-010 (F-40, GUI-10, GUI-30): вхід показує «Hi, Іван», Profile і Logout; після виходу знову поля входу")
    void successfulLoginShowsGreeting() {
        // Arrange: свіжий акаунт замість T3_existing (його може видалити постачальник demo)
        DemoUser user = DemoUser.register(driver, wait);

        // Act, крок 1: головна сторінка, верхня панель
        driver.get(BASE_URL);
        WebElement loginField = wait.until(ExpectedConditions.visibilityOfElementLocated(DemoUser.LOGIN_INPUT));
        WebElement passwordField = driver.findElement(DemoUser.PASSWORD_INPUT);
        WebElement loginButton = driver.findElement(DemoUser.LOGIN_BUTTON);
        boolean registerShown = driver.findElement(
                By.xpath("//*[self::a or self::button][normalize-space()='Register']")).isDisplayed();
        boolean topBarShown = loginField.isDisplayed() && passwordField.isDisplayed()
                && loginButton.isDisplayed() && registerShown;

        // Act, кроки 2–3: логін відкритим текстом, пароль замасковано
        loginField.sendKeys(user.login);
        passwordField.sendKeys(DemoUser.PASSWORD);
        String loginType = loginField.getAttribute("type");
        String passwordType = passwordField.getAttribute("type");

        // Act, крок 4: вхід
        loginButton.click();
        WebElement logout = wait.until(ExpectedConditions.visibilityOfElementLocated(DemoUser.LOGOUT_BUTTON));
        WebElement greeting = driver.findElement(By.xpath("//*[contains(normalize-space(text()),'Hi,')]"));
        WebElement profile = driver.findElement(By.xpath("//a[contains(text(),'Profile')]"));
        boolean greetingOk = greeting.getText().contains("Hi, " + user.firstName);
        boolean profileShown = profile.isDisplayed();
        boolean logoutShown = logout.isDisplayed();

        // Act, крок 5: вихід
        logout.click();
        boolean loginFieldsBack = wait.until(ExpectedConditions.visibilityOfElementLocated(DemoUser.LOGIN_INPUT)).isDisplayed()
                && driver.findElement(DemoUser.PASSWORD_INPUT).isDisplayed();

        // Assert
        assertAll("Успішний вхід (TC-010)",
                () -> assertTrue(topBarShown, "Крок 1: у верхній панелі мають бути Login, Password, Login і Register (GUI-10)"),
                () -> assertEquals("text", loginType, "Крок 2: логін має відображатися відкритим текстом"),
                () -> assertEquals("password", passwordType, "Крок 3: пароль має бути замасковано"),
                () -> assertTrue(greetingOk, "Крок 4: очікується «Hi, " + user.firstName + "», отримано: " + greeting.getText()),
                () -> assertTrue(profileShown, "Крок 4: посилання Profile має бути видимим (GUI-30)"),
                () -> assertTrue(logoutShown, "Крок 4: кнопка Logout має бути видимою (GUI-30)"),
                () -> assertTrue(loginFieldsBack, "Крок 5: після виходу знову мають бути поля Login і Password")
        );
    }
}
