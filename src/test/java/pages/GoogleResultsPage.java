package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class GoogleResultsPage {
    private WebDriverWait wait;


    private By searchContainerLocator = By.id("search");

    private By seleniumLinkLocator = By.xpath("//a[contains(@href, 'selenium.dev/documentation')]//h3");


    // Constructor
    public GoogleResultsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Acciones
    public void esperarResultados() {
        wait.until(ExpectedConditions.presenceOfElementLocated(searchContainerLocator));
    }

    public void clicEnEnlaceSelenium() {
        WebElement seleniumLink = wait.until(ExpectedConditions.elementToBeClickable(seleniumLinkLocator));
        seleniumLink.click();
    }
}