package com.automatizacion.tasks;

import com.automatizacion.models.Mascota;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import io.restassured.http.ContentType;

public class CrearMascota implements Task {

    private final String nombre;

    public CrearMascota(String nombre) {
        this.nombre = nombre;
    }

    public static CrearMascota conNombre(String nombre) {
        return Tasks.instrumented(CrearMascota.class, nombre);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        long id = System.currentTimeMillis();
        Mascota mascota = new Mascota(id, nombre, "available");

        SerenityRest.given()
                .contentType(ContentType.JSON)
                .body(mascota)
                .post("/pet");

        actor.remember("mascotaId", id);
        actor.remember("mascotaNombre", nombre);
    }
}
