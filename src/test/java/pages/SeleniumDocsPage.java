package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SeleniumDocsPage {
    private WebDriver driver;
    private WebDriverWait wait;


    private By titleLocator = By.tagName("h1");
    private By menuContainerLocator = By.cssSelector(".ul-1");
    private By menuLinksLocator = By.cssSelector(".ul-1 > li > a");

    // Constructor
    public SeleniumDocsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Acciones
    public void esperarCargaCompleta() {
        wait.until(ExpectedConditions.urlContains("selenium.dev"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(titleLocator));
        wait.until(ExpectedConditions.presenceOfElementLocated(menuContainerLocator));
    }

    public List<String> obtenerMenusDinamicos() {
        List<WebElement> menuWebElements = driver.findElements(menuLinksLocator);
        List<String> menuItemsDinamic = new ArrayList<>();

        for (WebElement element : menuWebElements) {
            String textoMenu = element.getText().trim();
            if (!textoMenu.isEmpty()) {
                menuItemsDinamic.add(textoMenu);
            }
        }
        return menuItemsDinamic;
    }

    public void navegarAItem(String itemText) throws InterruptedException {
        By itemLateralLocator = By.xpath("//ul[contains(@class, 'ul-1')]//a[normalize-space()='" + itemText + "']");
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(itemLateralLocator));
        link.click();
        Thread.sleep(500); // Pausa visual para la grabacion del video
    }
}