package tasks;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CrearBooking implements Task {

    private final String bookingData;

    public CrearBooking(String bookingData) {
        this.bookingData = bookingData;
    }

    public static CrearBooking withData(String bookingData) {
        return instrumented(CrearBooking.class, bookingData);
    }

    @Step("{0} crea una nueva reserva con los datos proporcionados")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to("/booking")
                        .with(request -> request
                                .header("Content-Type", "application/json")
                                .body(bookingData)
                                .log().all()
                        )
        );
        actor.remember("lastResponse", SerenityRest.lastResponse());
    }
    
    @Override
    public String toString() {
        return "Ejecuta un POST en el recurso /booking";
    }
}