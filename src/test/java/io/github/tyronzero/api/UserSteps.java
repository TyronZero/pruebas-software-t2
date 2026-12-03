package io.github.tyronzero.api;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.List;

import static net.serenitybdd.rest.SerenityRest.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class UserSteps {
    private String baseUri;
    private Response response;

    @Given("que consumo el servicio de usuarios")
    public void queConsumoElServicioDeUsuarios() {
        baseUri = "https://jsonplaceholder.typicode.com";
    }
    @When("realizo una petición GET")
    public void realizoUnaPeticionGet() {
        response = given()
                .baseUri(baseUri)
                .when()
                .get("/users");
        System.out.println("Status Code: " + response.getStatusCode());
    }

    @Then("el código de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int codigoEsperado) {
        assertEquals(codigoEsperado, response.getStatusCode());
    }

    @And("la lista de usuarios no debe estar vacía")
    public void laListaDeUsuarioNoDebeEstarVacia() {
        List<?> usuarios = response.jsonPath().getList("$");
        assertNotNull(usuarios);
        assertFalse(usuarios.isEmpty());
        System.out.println("Cantidad de usuarios: " + usuarios.size());
    }
}
