package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class GoogleHomePage {
    private WebDriver driver;
    private WebDriverWait wait;


    private By searchBoxLocator = By.name("q");

    // Constructor
    public GoogleHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Acciones
    public void irAGoogle() {
        driver.get("https://www.google.com");
    }

    public void buscarTexto(String texto) {
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(searchBoxLocator));
        searchBox.sendKeys(texto);
        searchBox.sendKeys(Keys.ENTER);
    }
}