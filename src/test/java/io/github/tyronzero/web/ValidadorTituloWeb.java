package io.github.tyronzero.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ValidadorTituloWeb {

    private static final String URL_GOOGLE = "https://www.google.com";
    private static final String TITULO_ESPERADO = "Google";

    private final boolean headless;
    private WebDriver driver;

    public ValidadorTituloWeb(boolean headless) {
        this.headless = headless;
    }

    public ValidadorTituloWeb(WebDriver driver) {
        this.headless = false;
        this.driver = driver;
    }

    public void abrirPagina(String url) {
        if (driver == null) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized", "--remote-allow-origins=*");
            if (headless) {
                options.addArguments("--headless=new");
            }
            driver = new ChromeDriver(options);
        }
        driver.get(url);
    }

    public String obtenerTitulo() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.not(ExpectedConditions.titleIs("")));
        return driver.getTitle();
    }

    public boolean validarTitulo(String titulo, String textoEsperado) {
        return titulo != null && titulo.toLowerCase().contains(textoEsperado.toLowerCase());
    }

    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("Navegador cerrado correctamente.");
        }
    }
    public boolean ejecutar(String url, String textoEsperado) {
        try {
            abrirPagina(url);
            String titulo = obtenerTitulo();
            boolean ok = validarTitulo(titulo, textoEsperado);

            System.out.println("URL: " + url);
            System.out.println("Título obtenido: '" + titulo + "'");
            System.out.println("Texto esperado: '" + textoEsperado + "'");
            System.out.println("Resultado: " + (ok ? "PRUEBA EXITOSA" : "PRUEBA FALLIDA"));
            return ok;
        } catch (Exception e) {
            System.out.println("Resultado: PRUEBA FALLIDA - " + e.getMessage());
            return false;
        } finally {
            cerrarNavegador();
        }
    }

    public static void main(String[] args) {
        boolean ok = new ValidadorTituloWeb(false).ejecutar(URL_GOOGLE, TITULO_ESPERADO);
        System.exit(ok ? 0 : 1);
    }
}
