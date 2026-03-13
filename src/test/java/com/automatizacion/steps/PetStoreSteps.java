package com.automatizacion.steps;

import com.automatizacion.questions.EstadoRespuesta;
import com.automatizacion.questions.NombreMascota;
import com.automatizacion.tasks.*;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class PetStoreSteps {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
        io.restassured.RestAssured.baseURI = "https://petstore.swagger.io/v2";
        OnStage.theActorCalled("Tester");
    }

    @Given("que preparo los datos de una nueva mascota con nombre {string}")
    public void prepararDatosMascota(String nombre) {
        OnStage.theActorInTheSpotlight().remember("nombreMascotaInicial", nombre);
    }

    @When("registro la mascota en el sistema")
    public void registrarMascota() {
        String nombre = OnStage.theActorInTheSpotlight().recall("nombreMascotaInicial");
        OnStage.theActorInTheSpotlight().attemptsTo(
                CrearMascota.conNombre(nombre)
        );
    }

    @Then("la mascota es creada exitosamente con código {int}")
    public void verificarCreacion(int codigo) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(EstadoRespuesta.deUltimaLlamada(), equalTo(codigo))
        );
    }

    @When("consulto la información de la mascota registrada")
    public void consultarMascota() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ConsultarMascota.registrada()
        );
    }

    @Then("los datos de la mascota son correctos")
    public void verificarDatos() {
        String nombreEsperado = OnStage.theActorInTheSpotlight().recall("mascotaNombre");
        OnStage.theActorInTheSpotlight().should(
                seeThat(NombreMascota.deUltimaLlamada(), equalTo(nombreEsperado))
        );
    }

    @When("actualizo el nombre de la mascota a {string}")
    public void actualizarMascota(String nuevoNombre) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ActualizarMascota.conNuevoNombre(nuevoNombre)
        );
    }

    @Then("la mascota es actualizada exitosamente con código {int}")
    public void verificarActualizacion(int codigo) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(EstadoRespuesta.deUltimaLlamada(), equalTo(codigo))
        );
    }

    @When("elimino la mascota del sistema")
    public void eliminarMascota() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarMascota.delSistema()
        );
    }

    @Then("la mascota ya no existe en el sistema")
    public void verificarEliminacion() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ConsultarMascota.registrada()
        );
        OnStage.theActorInTheSpotlight().should(
                seeThat(EstadoRespuesta.deUltimaLlamada(), equalTo(404))
        );
    }
}
