package com.automatizacion.tasks;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class EliminarMascota implements Task {

    public EliminarMascota() {}

    public static EliminarMascota delSistema() {
        return Tasks.instrumented(EliminarMascota.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        long id = actor.recall("mascotaId");

        SerenityRest.given()
                .delete("/pet/" + id);
    }
}
