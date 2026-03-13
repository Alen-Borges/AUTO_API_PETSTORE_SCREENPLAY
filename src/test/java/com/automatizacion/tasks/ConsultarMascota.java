package com.automatizacion.tasks;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class ConsultarMascota implements Task {

    public ConsultarMascota() {}

    public static ConsultarMascota registrada() {
        return Tasks.instrumented(ConsultarMascota.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        long id = actor.recall("mascotaId");

        SerenityRest.given()
                .get("/pet/" + id);
    }
}
