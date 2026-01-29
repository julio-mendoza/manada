package tasks;

import static net.serenitybdd.rest.SerenityRest.given;
import static net.serenitybdd.screenplay.GivenWhenThen.givenThat;
import static net.serenitybdd.screenplay.Tasks.instrumented;

import java.util.List;

import models.Booking;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import tasks.request.RequestCrearBooking;

public class CrearMultplesBookings implements Task {
    List<Booking> bookings;

    public CrearMultplesBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public static CrearMultplesBookings conBookings(List<Booking> bookings) {
        return instrumented(CrearMultplesBookings.class, bookings);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        for(Booking booking : bookings) {
            actor.attemptsTo(
                RequestCrearBooking.conBooking(booking)
            );
            givenThat(actor).wasAbleTo(
                CrearBooking.withData(actor.recall("requestBody"))
            );
        }

        
            
    }

}
