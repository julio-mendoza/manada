package tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static org.hamcrest.CoreMatchers.equalTo;

import net.serenitybdd.rest.Ensure;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

public class VerificarNombreReserva implements Task {
    private String nombreEsperado;

    public VerificarNombreReserva(String nombreEsperado) {
        this.nombreEsperado = nombreEsperado;
    }

    public static VerificarNombreReserva esperado(String nombreEsperado) {
        return instrumented(VerificarNombreReserva.class, nombreEsperado);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Ensure.that("El nombre en la primera reserva consultada es correcto", 
            response -> response.body("firstname", equalTo(nombreEsperado)));
    }
}
