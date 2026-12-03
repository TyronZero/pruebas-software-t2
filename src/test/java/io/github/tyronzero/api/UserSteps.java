package io.github.tyronzero.api;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;


public class UserSteps {
    private Response response;

    @Given("que consumo el servicio de usuarios")
    public void queConsumoElServicioDeUsuarios() {
        baseURI = "https://jsonplaceholder.typicode.com";
    }
    @When("realizo una petición GET")
    public void realizoUnaPeticionGet() {
        response = given()
                .when()
                .get("/users");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Cantidad de usuarios: " + response.jsonPath().getList("$").size());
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
    }
}
