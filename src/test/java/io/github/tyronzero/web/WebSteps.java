package io.github.tyronzero.web;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.annotations.Managed;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WebSteps {
    @Managed(driver = "chrome")
    WebDriver driver;

    private ValidadorTituloWeb validador;

    @Given("que abro la página pública {string}")
    public void abrirPaginaPublica(String url) {
        validador = new ValidadorTituloWeb(driver);
        validador.abrirPagina(url);
        System.out.println("URL: " + url);
    }

    @Then("el título de la página debe contener {string}")
    public void comprobarTitulo(String textoEsperado) {
        String titulo = validador.obtenerTitulo();
        boolean resultado = validador.validarTitulo(titulo, textoEsperado);
        System.out.println("Título obtenido: '" + titulo + "'");
        System.out.println("Texto esperado: '" + textoEsperado + "'");
        System.out.println("Resultado: " + (resultado ? "PRUEBA EXITOSA" : "PRUEBA FALLIDA"));
        assertTrue(resultado,
                () -> "Se esperaba '" + textoEsperado + "' en el título, pero se obtuvo '" + titulo + "'");
    }

    @After("@web")
    public void cerrarNavegador() {
        if (validador != null) {
            validador.cerrarNavegador();
        }
    }
}
