package stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.givenThat;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.GivenWhenThen.then;
import static org.hamcrest.CoreMatchers.equalTo;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import questions.ObtenerElServicioEstaDisponible;
import questions.ObtenerStatus;
import tasks.ActualizarBookingCompleto;
import tasks.CrearBooking;
import tasks.ValidarDisponibilidadServicio;
import tasks.request.RequestActualizarBooking;
import tasks.request.RequestCrearBooking;

public class FlujoCompletoConValidacionSteps {
    private Actor actor;

    @When("el servicio de reservas esta disponible en {string}")
    public void el_servicio_de_reservas_esta_disponible(String rutaPing) {
        if (CrearReserva.actor != null) {
            actor = CrearReserva.actor;
        } else {
            actor = Actor.named("Usuario").whoCan(CallAnApi.at(CrearReserva.urlBase));
            CrearReserva.actor = actor;
        }
        givenThat(this.actor).wasAbleTo(
            ValidarDisponibilidadServicio.en(rutaPing));
        Boolean disponible = ObtenerElServicioEstaDisponible.conRespuesta("Created").answeredBy(actor);
        if (!disponible) {
            throw new AssertionError("El servicio de reservas no está disponible");
        }
    }

    @When("creo multiples reservas:")
    public void creo_multiples_reservas(DataTable dataTable) {
        var reservas = dataTable.asMaps(String.class, String.class);
        for (var reserva : reservas) {
            actor.attemptsTo(
                RequestCrearBooking.conDatos(
                    reserva.get("nombre"),
                    reserva.get("apellido"),
                    Integer.valueOf(reserva.get("precioTotal")),
                    Boolean.valueOf(reserva.get("pagado")),
                    reserva.get("fechaInicio"),
                    reserva.get("fechaFin"),
                    reserva.get("adicionales")
                )
            );
            givenThat(actor).wasAbleTo(
                CrearBooking.withData(actor.recall("requestBody"))
            );
            Response response = actor.recall("lastResponse");
            int bookingId = response.jsonPath().getInt("bookingid");
            actor.remember("bookingId" + reserva.get("numero"), bookingId);
            actor.remember("response" + reserva.get("numero"), response);
        }
    }

    @When("actualizo la reserva numero {int} con los siguientes datos:")
    public void actualizo_la_reserva_numero_con_los_siguientes_datos(int numeroReserva, DataTable dataTable) {
        var datos = dataTable.asMaps(String.class, String.class);
        actor.attemptsTo(
            RequestActualizarBooking.conDatos(
                datos.get(0).get("nombre"),
                datos.get(0).get("apellido"),
                Integer.valueOf(datos.get(0).get("precioTotal")),
                Boolean.valueOf(datos.get(0).get("pagado")),
                datos.get(0).get("fechaInicio"),
                datos.get(0).get("fechaFin"),
                datos.get(0).get("adicionales")
            )
        );
        givenThat(actor).wasAbleTo(
            ActualizarBookingCompleto.withData(
                actor.recall("bookingId" + numeroReserva),
                actor.recall("actualizarBookingRequestBody"))
        );
    }

    @Then("la reserva se actualiza completamente")
    public void la_reserva_se_actualiza_completamente() {
        actor = CrearReserva.actor;
        then(actor).should(
                seeThat("codigo de respuesta", ObtenerStatus.value(), equalTo(200))
        );
    }

    @Then("los datos de la reserva numero {int} no han cambiado")
    public void los_datos_de_la_reserva_numero_no_han_cambiado(int i) {
        // Write code here that turns the phrase above into concrete actions
    }

    @Then("los datos de la reserva numero {int} han cambiado")
    public void los_datos_de_la_reserva_numero_han_cambiado(int i) {
        // Write code here that turns the phrase above into concrete actions
    }

    

    

   

    // @Then("guardo los datos de la reserva #{int}")
    // public void guardo_los_datos_de_la_reserva_creada(int numeroReserva) {
    //     actor = CrearReserva.actor;
    //     Response response = (Response)actor.recall("lastResponse");
    //     int bookingId = response.jsonPath().getInt("bookingid");
    //     actor.remember("bookingId" + numeroReserva, bookingId);
    //     actor.remember("response" + numeroReserva, response);
    // }
}
