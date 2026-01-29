package tasks;

import static net.serenitybdd.screenplay.GivenWhenThen.givenThat;
import static net.serenitybdd.screenplay.Tasks.instrumented;

import java.util.Map;

import io.restassured.response.Response;
import models.Booking;
import models.BookingResponse;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import tasks.request.RequestCrearBooking;

public class CrearMultplesBookings implements Task {
    private Map<Integer, Booking> bookings;

    public CrearMultplesBookings(Map<Integer, Booking> bookings) {
        this.bookings = bookings;
    }

    public static CrearMultplesBookings conBookings(Map<Integer, Booking> bookings) {
        return instrumented(CrearMultplesBookings.class, bookings);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        for(int numero : bookings.keySet()) {
            actor.attemptsTo(
                RequestCrearBooking.conBooking(bookings.get(numero))
            );
            givenThat(actor).wasAbleTo(
                CrearBooking.withData(actor.recall("requestBody"))
            );
            Response response = actor.recall("lastResponse");
            BookingResponse bookingResponse = response.jsonPath().getObject("", BookingResponse.class);
            actor.remember("bookingId" + numero, bookingResponse.getBookingid());
            actor.remember("response" + numero, bookingResponse.getBooking());
        }
        actor.remember("numeroReservas", bookings.keySet());
    }
}
