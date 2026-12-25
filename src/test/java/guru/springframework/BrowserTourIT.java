package guru.springframework;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BrowserTourIT {

    private static final boolean VISIBLE = Boolean.getBoolean("demo.visible");

    @LocalServerPort
    private int port;

    private ChromeDriver driver;

    @Test
    void followTheWalkthrough() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        if (!VISIBLE) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().setSize(new Dimension(1280, 900));
        driver.get("http://localhost:" + port + "/");
        checkPage("Two servings", "300 g", "200 g");
        var field = driver.findElement(By.id("servings"));
        field.clear();
        field.sendKeys("4");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        checkPage("Four servings", "600 g", "400 g");
        compactView();
        driver.findElement(By.linkText("Reset")).click();
        checkPage("Reset recipe", "300 g", "200 g");
    }

    private void compactView() {
        driver.manage().window().setSize(new Dimension(412, 840));
    }

    private void checkPage(String step, String... expected) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.withMessage(step);
        for (String phrase : expected) {
            wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("main"), phrase));
        }
        String fits = "return document.documentElement.scrollWidth <= document.documentElement.clientWidth";
        assertEquals(Boolean.TRUE, driver.executeScript(fits), step + " should fit the viewport");
        if (VISIBLE) {
            System.out.println(step);
            TimeUnit.SECONDS.sleep(2);
        }
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

}
