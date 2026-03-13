package com.automatizacion.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class NombreMascota implements Question<String> {

    public static NombreMascota deUltimaLlamada() {
        return new NombreMascota();
    }

    @Override
    public String answeredBy(Actor actor) {
        return SerenityRest.lastResponse().jsonPath().getString("name");
    }
}
