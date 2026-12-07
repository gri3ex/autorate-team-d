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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.Disabled;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UI-тести Selenium WebDriver 4: голосування за модель автомобіля (TC-017, TC-018 зі Спринту 3; вимоги F-90, GUI-80, BL-40, BL-50).
 * Запуск: mvn test -DexcludedGroups=none -Dtest=VoteUiTest
 * Автор: Черкасова Вікторія (Інженер з тестування)
 */
@Tag("ui")
@DisplayName("UI: голосування за модель автомобіля (TC-017, TC-018)")
class VoteUiTest {

    private static final String BASE_URL = "https://buggy.justtestit.org";

    private WebDriver driver;
    private WebDriverWait wait;

    private final By loginInput = By.name("login");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button.btn.btn-success");
    private final By logoutButton = By.xpath("//button[contains(text(),'Logout')]");

    private final By overallRatingLink = By.cssSelector("a[href='/overall']");
    private final By votesCounter = By.xpath("//div[contains(@class,'card')]//h4[contains(text(),'Votes')]/strong");
    private final By ratingSelect = By.id("rating");
    private final By commentTextarea = By.id("comment");
    private final By voteButton = By.xpath("//button[normalize-space()='Vote!']");
    private final By voteSuccessMessage = By.cssSelector("p.card-text");
    private final By commentsTableRows = By.cssSelector("table.table tbody tr");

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

    private void login(String username, String password) {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginInput)).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
    }

    private void openModelByName(String modelName) {
        wait.until(ExpectedConditions.elementToBeClickable(overallRatingLink)).click();
        By modelLink = By.linkText(modelName);
        wait.until(ExpectedConditions.elementToBeClickable(modelLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(votesCounter));
    }

    private void selectRatingIfPresent(String ratingValue) {
        List<WebElement> selects = driver.findElements(ratingSelect);
        if (!selects.isEmpty() && selects.get(0).isDisplayed()) {
            new Select(selects.get(0)).selectByVisibleText(ratingValue);
        }
    }

    @Test
    @Disabled("Demo-сайт видалив тестові акаунти (T3_dmitry_1 тощо). Потребує створення акаунта в @BeforeEach")
    @DisplayName("TC-017 (F-90, GUI-80, BL-40, BL-50): успішне голосування за модель з оцінкою 5 та коментарем")
    void successfulVoteIncrementsCounter() {
        // Arrange (тестові дані з test-cases_new.xlsx -> TC-017; для повторного прогону використати новий акаунт/модель)
        login("T3_dmitry_1", "Passw0rd!1");
        openModelByName("Diablo");

        int initialVotes = Integer.parseInt(driver.findElement(votesCounter).getText().trim());
        String commentText = "Чудовий класичний суперкар";

        // Act
        selectRatingIfPresent("5");
        WebElement commentField = wait.until(ExpectedConditions.visibilityOfElementLocated(commentTextarea));
        commentField.clear();
        commentField.sendKeys(commentText);
        driver.findElement(voteButton).click();

        // Assert
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(voteSuccessMessage));
        int updatedVotes = Integer.parseInt(driver.findElement(votesCounter).getText().trim());
        List<WebElement> rows = driver.findElements(commentsTableRows);

        assertAll("Перевірка зарахування голосу з оцінкою та коментарем (F-90, GUI-80)",
                () -> assertTrue(message.getText().contains("Thank you for your vote!"),
                        "Очікується повідомлення «Thank you for your vote!», отримано: " + message.getText()),
                () -> assertEquals(initialVotes + 1, updatedVotes,
                        "Лічильник голосів має збільшитися на 1"),
                () -> assertTrue(driver.findElements(voteButton).isEmpty(),
                        "Кнопка Vote! має зникнути після голосування"),
                () -> assertFalse(rows.isEmpty(),
                        "Таблиця коментарів повинна містити новий запис")
        );
    }

    @Test
    @Disabled("Demo-сайт видалив тестові акаунти (T3_dmitry_2 тощо)")
    @DisplayName("TC-018 (F-90, BL-50): відхилення голосу з порожнім коментарем")
    void emptyCommentVoteRejected() {
        // Arrange (тестові дані з test-cases_new.xlsx -> TC-018)
        login("T3_dmitry_2", "Passw0rd!2");
        openModelByName("F40");

        int initialVotes = Integer.parseInt(driver.findElement(votesCounter).getText().trim());
        int initialCommentsCount = driver.findElements(commentsTableRows).size();

        // Act
        selectRatingIfPresent("4");
        WebElement commentField = wait.until(ExpectedConditions.visibilityOfElementLocated(commentTextarea));
        commentField.clear();
        driver.findElement(voteButton).click();

        // Assert
        int currentVotes = Integer.parseInt(driver.findElement(votesCounter).getText().trim());
        int currentCommentsCount = driver.findElements(commentsTableRows).size();

        assertAll("Перевірка відхилення голосу з порожнім коментарем (F-90, BL-50)",
                () -> assertEquals(initialVotes, currentVotes,
                        "Лічильник голосів не повинен змінитися при порожньому коментарі"),
                () -> assertEquals(initialCommentsCount, currentCommentsCount,
                        "Новий коментар не повинен додатися у таблицю"),
                () -> assertTrue(driver.findElement(voteButton).isDisplayed(),
                        "Форма голосування повинна залишатися доступною")
        );
    }
}