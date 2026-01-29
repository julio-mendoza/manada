package questions;

import net.serenitybdd.screenplay.Question;

import static net.serenitybdd.rest.SerenityRest.lastResponse;

public class ObtenerLaReservaNoExiste implements Question<Boolean> {

    @Override
    public Boolean answeredBy(net.serenitybdd.screenplay.Actor actor) {
        int statusCode = lastResponse().statusCode();
        return statusCode == 404;
    }

    public static ObtenerLaReservaNoExiste value() {
        return new ObtenerLaReservaNoExiste();
    }
}
