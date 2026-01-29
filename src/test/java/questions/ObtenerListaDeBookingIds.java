package questions;

import java.util.List;

import models.BookingId;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

public class ObtenerListaDeBookingIds implements Question<List<BookingId>> {

    @Override
    public List<BookingId> answeredBy(net.serenitybdd.screenplay.Actor actor) {
        List<BookingId> bookingIds = SerenityRest.lastResponse().jsonPath().getList("", BookingId.class);
        actor.remember("bookingIds", bookingIds);
        if (!bookingIds.isEmpty()) {
            actor.remember("primerBookingId", bookingIds.get(0).getBookingid());
        }
        return bookingIds;
    }

    public static ObtenerListaDeBookingIds value() {
        return new ObtenerListaDeBookingIds();
    }

}
