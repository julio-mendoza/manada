package tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

public class BuscarMultiplesReservas implements Task {

    private String nombre;
    private String apellido;

    public BuscarMultiplesReservas(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public static Performable conNombreYApellido(String nombre, String apellido) {
        return instrumented(BuscarMultiplesReservas.class, nombre, apellido);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Get.resource("/booking")
                .with(request -> request
                    .queryParam("firstname", nombre)
                    .queryParam("lastname", apellido)
                )
        );
    }

}
