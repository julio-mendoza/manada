package questions;

import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static net.serenitybdd.rest.SerenityRest.lastResponse;

public class ObtenerCampo implements Question<String> {
    private final String campo;

    public ObtenerCampo(String campo) {
        this.campo = campo;
    }

    public static ObtenerCampo llamado(String campo) {
        return new ObtenerCampo(campo);
    }

    @Override
    public String answeredBy(Actor actor) {
        Response response = lastResponse();
        return response.jsonPath().getString(campo);
    }
}
