package tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import org.json.JSONObject;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

public class ActualizarBookingCompleto implements Task{

    private int bookingId;
    private JSONObject requestBody;

    public ActualizarBookingCompleto(int bookingId, JSONObject requestBody) {
        this.bookingId = bookingId;
        this.requestBody = requestBody;
    }

    public static Performable withData(int bookingId, JSONObject requestBody) {
        return instrumented(ActualizarBookingCompleto.class, bookingId, requestBody);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Put.to("/booking/{id}")
                .with(request -> request
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .body(requestBody.toString())
                    .pathParam("id", bookingId)
                    .log().all()
                )
        );
        actor.remember("actualizarCompletoResponse", SerenityRest.lastResponse());
    }

    @Override
    public String toString() {
        return "Ejecuta un PUT en el recurso /booking/" + bookingId;
    }
}
