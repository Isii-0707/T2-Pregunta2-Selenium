
package com.cibertec.acmebank;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        Path archivoHtml = Path.of(
                "src", "main", "resources", "login_acmebank.html"
        );

        driver.get(archivoHtml.toAbsolutePath().toUri().toString());
    }

    @Test
    void verificarConfiguracionWebDriver() {
        assertNotNull(driver);
        assertTrue(driver.getTitle().contains("ACME Bank"));
    }

    @AfterEach
    void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
