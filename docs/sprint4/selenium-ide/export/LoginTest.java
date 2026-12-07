// Експорт з Selenium IDE (Java JUnit 5)
package ua.kpi.tzyapz.autorate.ui;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
public class LoginTest {
  private WebDriver driver;
  private WebDriverWait wait;

  @BeforeEach
  public void setUp() {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--headless=new");
    driver = new ChromeDriver(options);
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }

  @Test
  public void testLogin() {
    driver.get("https://buggy.justtestit.org");
    driver.findElement(By.name("login")).sendKeys("T3_valid_user");
    driver.findElement(By.name("password")).sendKeys("ValidPass1");
    driver.findElement(By.cssSelector("button.btn.btn-success")).click();
    assertTrue(wait.until(d -> d.findElement(By.xpath("//button[contains(text(),'Logout')]")).isDisplayed()));
  }

  @AfterEach
  public void tearDown() {
    if (driver != null) driver.quit();
  }
}