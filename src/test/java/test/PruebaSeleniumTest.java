package test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import pages.GoogleHomePage;
import pages.GoogleResultsPage;
import pages.SeleniumDocsPage;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class PruebaSeleniumTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        options.addArguments("--disable-blink-features=AutomationControlled");

        // incognito debito a que salta captcha
        options.addArguments("--incognito");

        driver = WebDriverManager.chromedriver()
                .browserInDocker()
                .enableRecording()
                .capabilities(options)
                .create();

        driver.manage().window().maximize();
    }

    @Test
    public void ejercicioPracticoExamen() throws IOException {


        GoogleHomePage googleHome = new GoogleHomePage(driver);
        GoogleResultsPage googleResults = new GoogleResultsPage(driver);
        SeleniumDocsPage seleniumDocs = new SeleniumDocsPage(driver);


        googleHome.irAGoogle();


        googleHome.buscarTexto("Documentación de selenium");

        googleResults.esperarResultados();
        tomarCaptura("1_resultados_busqueda.png");
        googleResults.clicEnEnlaceSelenium();

        seleniumDocs.esperarCargaCompleta();
        tomarCaptura("2_home_documentacion.png");

        List<String> menus = seleniumDocs.obtenerMenusDinamicos();
        System.out.println("Se extrajeron " + menus.size() + " menus dinamicamente: " + menus);

        for (String item : menus) {
            try {
                seleniumDocs.navegarAItem(item);
                System.out.println("Navegado correctamente a: " + item);
            } catch (Exception e) {
                System.out.println("No se pudo navegar al ítem: " + item);
            }
        }
    }

    public void tomarCaptura(String nombreArchivo) throws IOException {
        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(scrFile, new File("./capturas/" + nombreArchivo));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}