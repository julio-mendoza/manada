package tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

public class ValidarDisponibilidadServicio implements Task {
    private final String rutaPing;

    public ValidarDisponibilidadServicio(String rutaPing) {
        this.rutaPing = rutaPing;
    }

    public static ValidarDisponibilidadServicio en(String rutaPing) {
        return instrumented(ValidarDisponibilidadServicio.class, rutaPing);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Get.resource(rutaPing)
                .with(request -> request
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .log().all()
                )
        );
    }
}
