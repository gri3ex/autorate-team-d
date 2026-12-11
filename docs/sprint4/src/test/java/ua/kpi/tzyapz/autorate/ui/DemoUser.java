package ua.kpi.tzyapz.autorate.ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Тестовий користувач demo-застосунку. Створюється через форму реєстрації перед кожним тестом, тому тести не
 * залежать від акаунтів T3_*, які постачальник demo може видалити, і кожен тест голосує від «свіжого» акаунта
 * (F-100: голос за модель подається один раз). Ім'я «Іван» збігається з привітанням «Hi, Іван» у кейсі TC-010.
 * Локатори полів реєстрації (id=username, firstName, lastName, password, confirmPassword) потрібно звірити
 * в DevTools під час першого запуску; текст успіху «Registration is successful» узято зі скриншота TC-002.
 */
final class DemoUser {

    static final String BASE_URL = "https://buggy.justtestit.org";
    static final String PASSWORD = "Passw0rd!1";

    static final By LOGIN_INPUT = By.name("login");
    static final By PASSWORD_INPUT = By.name("password");
    static final By LOGIN_BUTTON = By.cssSelector("button.btn.btn-success");
    static final By LOGOUT_BUTTON = By.xpath("//button[contains(text(),'Logout')]");

    final String login;
    final String firstName = "Іван";
    final String lastName = "Тестенко";

    private DemoUser(String login) {
        this.login = login;
    }

    /** Реєструє користувача з унікальним логіном; браузер лишається на сторінці реєстрації. */
    static DemoUser register(WebDriver driver, WebDriverWait wait) {
        DemoUser user = new DemoUser("T4_" + (System.currentTimeMillis() % 1_000_000_000L));
        driver.get(BASE_URL + "/register");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys(user.login);
        driver.findElement(By.id("firstName")).sendKeys(user.firstName);
        driver.findElement(By.id("lastName")).sendKeys(user.lastName);
        driver.findElement(By.id("password")).sendKeys(PASSWORD);
        driver.findElement(By.id("confirmPassword")).sendKeys(PASSWORD);
        driver.findElement(By.xpath(
                "//h2[contains(.,'Register with Buggy Cars Rating')]/following::button[normalize-space()='Register'][1]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(normalize-space(text()),'Registration is successful')]")));
        return user;
    }

    /** Відкриває головну і входить із вказаним паролем; результат перевіряє тест. */
    void logInWith(WebDriver driver, WebDriverWait wait, String password) {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_INPUT)).sendKeys(login);
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
    }

    /** Вхід із правильним паролем і очікуванням кнопки Logout (передумова тесту, жорстка перевірка). */
    void logInAndWait(WebDriver driver, WebDriverWait wait) {
        logInWith(driver, wait, PASSWORD);
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGOUT_BUTTON));
    }
}
