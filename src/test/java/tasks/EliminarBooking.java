package tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Delete;

public class EliminarBooking implements Task {
    private int bookingId;

    public EliminarBooking(int bookingId) {
        this.bookingId = bookingId;
    }
    
    public static EliminarBooking conBookingId(int bookingId) {
        return instrumented(EliminarBooking.class, bookingId);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Delete.from("/booking/{id}")
                .with(request -> request
                    .pathParam("id", bookingId)
                    .log().all()
                )
        );
    }


    
    
}
