package questions;

import models.Booking;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static net.serenitybdd.rest.SerenityRest.lastResponse;

public class ObtenerBooking implements Question<Booking> {

    @Override
    public Booking answeredBy(Actor actor) {
        return lastResponse().jsonPath().getObject("booking", Booking.class);
    }

    public static ObtenerBooking ofCreatedBooking() {
        return new ObtenerBooking();
    }
}