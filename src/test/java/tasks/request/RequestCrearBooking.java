package tasks.request;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import org.json.JSONObject;

import models.Booking;
import models.BookingDates;

public class RequestCrearBooking implements Task {
    private Booking booking;

    public RequestCrearBooking(Booking booking) {
        this.booking = booking;
    }

    public static RequestCrearBooking conDatos(String firstname, String lastname, Integer totalprice, Boolean depositpaid, String fechaInicio, String fechaFin, String additionalneeds) {
        Booking booking = new Booking(
            firstname,
            lastname,
            totalprice,
            depositpaid,
            new BookingDates(fechaInicio, fechaFin),
            additionalneeds);
        return Tasks.instrumented(RequestCrearBooking.class, booking);
    }

    public static RequestCrearBooking conBooking(Booking booking) {
        return instrumented(RequestCrearBooking.class, booking);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        JSONObject requestBody = new JSONObject(booking);

        actor.remember("requestBody", requestBody.toString());

    }
}
