package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ConsultarBooking implements Task {

    private final Integer bookingId;

    public ConsultarBooking(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public static ConsultarBooking byId(Integer bookingId) {
        return instrumented(ConsultarBooking.class, bookingId);
    }

    @Step("{0} recupera la reserva con id #bookingId")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/booking/{id}")
                        .with(request -> request.pathParam("id", bookingId))
        );
    }
}