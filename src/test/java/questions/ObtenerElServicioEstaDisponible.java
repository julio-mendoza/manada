package questions;

import net.serenitybdd.screenplay.Question;

import static net.serenitybdd.rest.SerenityRest.lastResponse;

public class ObtenerElServicioEstaDisponible implements Question<Boolean> {
    private String respuestaEsperada;

    public ObtenerElServicioEstaDisponible(String respuestaEsperada) {
        this.respuestaEsperada = respuestaEsperada;
    }

    @Override
    public Boolean answeredBy(net.serenitybdd.screenplay.Actor actor) {
        int statusCode = lastResponse().statusCode();
        String respuestaPing = lastResponse().asString();
        return statusCode == 201 && respuestaEsperada.equals(respuestaPing);
    }

    public static ObtenerElServicioEstaDisponible conRespuesta(String respuestaEsperada) {
        return new ObtenerElServicioEstaDisponible(respuestaEsperada);
    }
}
