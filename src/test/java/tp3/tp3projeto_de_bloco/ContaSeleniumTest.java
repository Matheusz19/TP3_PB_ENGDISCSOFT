package tp3.tp3projeto_de_bloco;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ContaSeleniumTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @AfterAll
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void fluxoCompletoCRUD() {

        driver.get("http://localhost:" + port + "/contas");

        driver.findElement(By.name("nome")).sendKeys("ContaTeste");
        driver.findElement(By.name("saldo")).sendKeys("500");
        driver.findElement(By.cssSelector("button.btn-primary")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("body"), "ContaTeste"));

        assertThat(driver.getPageSource()).contains("ContaTeste");

        WebElement editarBtn = driver.findElement(By.xpath("//td[text()='ContaTeste']/following-sibling::td/button"));
        editarBtn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("modalSaldo")));

        WebElement saldoInput = driver.findElement(By.id("modalSaldo"));
        saldoInput.clear();
        saldoInput.sendKeys("999");

        driver.findElement(By.cssSelector("#formEditar button.btn-warning")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("body"), "999"));

        assertThat(driver.getPageSource()).contains("999");

        WebElement excluirBtn = driver.findElement(By.xpath("//td[text()='ContaTeste']/following-sibling::td/form/button[contains(@class,'btn-danger')]"));

        ((JavascriptExecutor) driver)
                .executeScript("window.confirm = function(){return true;}");

        excluirBtn.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//td[text()='ContaTeste']")));

        assertThat(driver.getPageSource()).doesNotContain("ContaTeste");
    }
}