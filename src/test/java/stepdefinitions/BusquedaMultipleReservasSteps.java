package stepdefinitions;

import static net.serenitybdd.screenplay.conditions.Check.whether;
import static net.serenitybdd.screenplay.GivenWhenThen.givenThat;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.GivenWhenThen.then;
import static org.hamcrest.CoreMatchers.any;
import static org.hamcrest.CoreMatchers.equalTo;

import java.util.List;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import questions.ObtenerElArrayEstaVacio;
import questions.ObtenerListaDeBookingIds;
import questions.ObtenerStatus;
import tasks.BuscarMultiplesReservas;
import tasks.ConsultarBooking;
import tasks.ReportarMensaje;
import tasks.VerificarNombreReserva;

public class BusquedaMultipleReservasSteps {
    private Actor actor;
    
    @When("busco las reservas con nombre {string} y apellido {string}")
    public void busco_las_reservas_con_nombre_y_apellido(String nombre, String apellido) {
        actor = CrearReserva.actor;
        givenThat(actor).wasAbleTo(
            BuscarMultiplesReservas.conNombreYApellido(nombre, apellido)
        );
    }

    @Then("debo obtener una lista de reservas que coincidan con los criterios de busqueda")
    public void debo_obtener_una_lista_de_reservas_que_coincidan_con_los_criterios_de_busqueda() {
        then(actor).should(
            seeThat("codigo de respuesta", ObtenerStatus.value(), equalTo(200)),
            seeThat("la respuesta es una lista de reservas", ObtenerListaDeBookingIds.value(), any(List.class))
        );
    }

    @Then("si la lista no esta vacia, el primer resultado debe contener el nombre {string}")
    public void si_la_lista_no_esta_vacia_el_primer_resultado_debe_contener_el_nombre(String nombre) {
        Integer primerBookingId = actor.recall("primerBookingId");
        then(actor).attemptsTo(
            whether(ObtenerElArrayEstaVacio.value())
                .andIfSo(
                    ReportarMensaje.conElMensaje("No se encontraron reservas.")
                )
                .otherwise(
                    ConsultarBooking.byId(primerBookingId),
                    VerificarNombreReserva.esperado(nombre)
                )
        );
    }
}
