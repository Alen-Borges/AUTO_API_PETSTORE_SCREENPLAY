package com.automatizacion.tasks;

import com.automatizacion.models.Mascota;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import io.restassured.http.ContentType;

public class ActualizarMascota implements Task {

    private final String nuevoNombre;

    public ActualizarMascota(String nuevoNombre) {
        this.nuevoNombre = nuevoNombre;
    }

    public static ActualizarMascota conNuevoNombre(String nuevoNombre) {
        return Tasks.instrumented(ActualizarMascota.class, nuevoNombre);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        long id = actor.recall("mascotaId");
        Mascota mascota = new Mascota(id, nuevoNombre, "available");

        SerenityRest.given()
                .contentType(ContentType.JSON)
                .body(mascota)
                .put("/pet");

        actor.remember("mascotaNombre", nuevoNombre);
    }
}
