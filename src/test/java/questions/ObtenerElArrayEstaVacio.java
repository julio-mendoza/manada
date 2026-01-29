package questions;

import java.util.List;

import models.BookingId;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ObtenerElArrayEstaVacio implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        List<BookingId> bookingIds = actor.recall("bookingIds");
        return bookingIds.isEmpty();
    }

    public static ObtenerElArrayEstaVacio value() {
        return new ObtenerElArrayEstaVacio();
    }       

}
