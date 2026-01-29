package tasks.request;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import org.json.JSONObject;

import models.Booking;
import models.BookingDates;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

public class RequestActualizarBooking implements Task {

    private Booking booking;

    public RequestActualizarBooking(Booking booking) {
        this.booking = booking;
    }

    public static RequestActualizarBooking conDatos(String nombre, String apellido,
            int precioTotal, boolean pagado, String fechaInicio, String fechaFin, String adicionales) {
        Booking booking = new Booking(
            nombre,
            apellido,
            precioTotal,
            pagado,
            new BookingDates(fechaInicio, fechaFin),
            adicionales);
        return instrumented(RequestActualizarBooking.class, booking);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        JSONObject requestBody = new JSONObject(booking);
        actor.remember("actualizarBookingRequestBody", requestBody);
    }

    @Override
    public String toString() {
        return "Prepara el request de actualización de la reserva";
    }
}
