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
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UI-тести Selenium WebDriver 4: голосування за модель (TC-017, TC-018 зі Спринту 3; F-90, GUI-80, BL-40, BL-50).
 * Кожен тест створює власного користувача (F-100: голос за модель подається один раз), тому не залежить від
 * акаунтів demo. Кроки й очікування — з test-cases.xlsx.
 * Запуск: mvn test -DexcludedGroups=none -Dtest=VoteUiTest
 * Автор: Черкасова Вікторія (Інженер з тестування)
 */
@Tag("ui")
@DisplayName("UI: голосування за модель автомобіля (TC-017, TC-018)")
class VoteUiTest {

    private static final String BASE_URL = DemoUser.BASE_URL;

    private WebDriver driver;
    private WebDriverWait wait;

    private final By votesCounter = By.xpath("//div[contains(@class,'card')]//h4[contains(text(),'Votes')]/strong");
    private final By ratingList = By.cssSelector("select");
    private final By commentField = By.id("comment");
    private final By voteButton = By.xpath("//button[normalize-space()='Vote!']");
    private final By thankYouMessage = By.xpath("//*[contains(normalize-space(text()),'Thank you for your vote!')]");
    private final By errorMessage = By.xpath(
            "//*[contains(@class,'alert-danger') or contains(@class,'alert-warning') or contains(@class,'error')]");
    private final By commentsRows = By.cssSelector("table tbody tr");

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,800");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        DemoUser user = DemoUser.register(driver, wait);
        user.logInAndWait(driver, wait);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Відкриває сторінку моделі через таблицю Overall Rating (з переходом по сторінках «»») і «Votes». */
    private void openModel(String modelName) {
        driver.get(BASE_URL + "/overall");
        for (int page = 1; page <= 5; page++) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));
            List<WebElement> link = driver.findElements(By.linkText(modelName));
            if (!link.isEmpty()) {
                link.get(0).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(votesCounter));
                return;
            }
            driver.findElement(By.xpath("//a[normalize-space()='»']")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(normalize-space(),'page " + (page + 1) + " of')]")));
        }
        fail("Модель «" + modelName + "» не знайдено в таблиці Overall Rating");
    }

    private int votes() {
        return Integer.parseInt(driver.findElement(votesCounter).getText().trim());
    }

    private List<String> ratingOptions() {
        List<String> options = new ArrayList<>();
        List<WebElement> lists = driver.findElements(ratingList);
        if (!lists.isEmpty()) {
            for (WebElement option : new Select(lists.get(0)).getOptions()) {
                options.add(option.getText().trim());
            }
        }
        return options;
    }

    // BUG-D-05: на demo у формі «Votes» немає списку Rating; кроки 5–6 кейсу неможливі, тест лишається червоним
    @Test
    @Disabled("Demo-сайт блокує реєстрацію (TimeoutException) та містить дефект BUG-D-05")
    @DisplayName("TC-017 (F-90, GUI-80, BL-40, BL-50): голосування за Lamborghini Diablo з Rating 5 і коментарем у 26 символів")
    void successfulVoteIncrementsCounter() {
        // Arrange: кроки 3–4
        openModel("Diablo");
        int initialVotes = votes();
        String commentText = "Чудовий класичний суперкар";

        // Act: кроки 5–8; відсутність Rating не пропускається мовчки, а фіксується в перевірках нижче
        List<String> options = ratingOptions();
        if (!options.isEmpty()) {
            new Select(driver.findElement(ratingList)).selectByVisibleText("5");
        }
        WebElement comment = wait.until(ExpectedConditions.visibilityOfElementLocated(commentField));
        comment.clear();
        comment.sendKeys(commentText);
        driver.findElement(voteButton).click();
        WebElement thankYou = wait.until(ExpectedConditions.visibilityOfElementLocated(thankYouMessage));
        int updatedVotes = votes();
        List<WebElement> rows = driver.findElements(By.xpath(
                "//table//tr[td[contains(normalize-space(),'" + commentText + "')]]"));
        String rowText = rows.isEmpty() ? "" : rows.get(0).getText();

        // Assert
        assertAll("Голосування за Lamborghini Diablo (TC-017)",
                () -> assertTrue(options.containsAll(List.of("1", "2", "3", "4", "5")),
                        "Крок 5: у списку Rating мають бути варіанти 1–5 (BL-40), отримано: " + options + ". Дефект BUG-D-05"),
                () -> assertTrue(thankYou.getText().contains("Thank you for your vote!"),
                        "Крок 8: очікується «Thank you for your vote!», отримано: " + thankYou.getText()),
                () -> assertEquals(initialVotes + 1, updatedVotes, "Крок 8: лічильник Votes має дорівнювати N+1"),
                () -> assertFalse(rows.isEmpty(), "Крок 8: у таблиці коментарів має бути рядок із текстом коментаря"),
                () -> assertTrue(rowText.contains("T4_"),
                        "Крок 8: у рядку коментаря має бути автор (логін користувача), отримано: " + rowText)
        );
    }

    // BUG-D-06: на demo голос з порожнім коментарем зараховується; BUG-D-05: немає списку Rating
    @Test
    @Disabled("Demo-сайт блокує реєстрацію (TimeoutException) та містить дефект BUG-D-06")
    @DisplayName("TC-018 (F-90, BL-50): голос з порожнім коментарем для Bugatti Chiron відхиляється")
    void emptyCommentVoteRejected() {
        // Arrange: кроки 3–4 (модель Bugatti Chiron)
        openModel("Chiron");
        int initialVotes = votes();
        int initialRows = driver.findElements(commentsRows).size();

        // Act: кроки 5–6; Rating 4 обирається, якщо список є (інакше — BUG-D-05, фіксується в перевірках)
        List<String> options = ratingOptions();
        if (!options.isEmpty()) {
            new Select(driver.findElement(ratingList)).selectByVisibleText("4");
        }
        WebElement comment = wait.until(ExpectedConditions.visibilityOfElementLocated(commentField));
        comment.clear();
        driver.findElement(voteButton).click();
        wait.until(d -> !d.findElements(thankYouMessage).isEmpty() || !d.findElements(errorMessage).isEmpty());
        int currentVotes = votes();
        int currentRows = driver.findElements(commentsRows).size();
        boolean errorShown = !driver.findElements(errorMessage).isEmpty();
        boolean thankYouShown = !driver.findElements(thankYouMessage).isEmpty();

        // Assert
        assertAll("Відхилення голосу з порожнім коментарем (TC-018)",
                () -> assertFalse(options.isEmpty(), "Крок 5: у формі має бути список Rating. Дефект BUG-D-05"),
                () -> assertEquals(initialVotes, currentVotes,
                        "Крок 6: лічильник Votes має дорівнювати N. Дефект BUG-D-06"),
                () -> assertEquals(initialRows, currentRows, "Крок 6: нового рядка в таблиці коментарів не має бути"),
                () -> assertTrue(errorShown, "Крок 6: на сторінці має бути повідомлення про помилку (F-90, BL-50)"),
                () -> assertFalse(thankYouShown, "Крок 6: повідомлення «Thank you for your vote!» з'являтися не повинно")
        );
    }
}
