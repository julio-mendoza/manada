package stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.givenThat;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.GivenWhenThen.then;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.not;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import models.Booking;
import models.BookingDates;
import net.serenitybdd.rest.Ensure;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import questions.ObtenerCampo;
import questions.ObtenerElServicioEstaDisponible;
import questions.ObtenerLaReservaNoExiste;
import questions.ObtenerStatus;
import tasks.ActualizarBookingCompleto;
import tasks.ConsultarBooking;
import tasks.CrearMultplesBookings;
import tasks.EliminarBooking;
import tasks.ValidarDisponibilidadServicio;
import tasks.request.RequestActualizarBooking;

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
        List<Map<String, String>> reservas = dataTable.asMaps(String.class, String.class);
        Map<Integer, Booking> bookings = new HashMap<>();

        for (var reserva : reservas) {
            bookings.put(
                Integer.valueOf(reserva.get("numero")),
                new Booking(
                    reserva.get("nombre"),
                    reserva.get("apellido"),
                    Integer.valueOf(reserva.get("precioTotal")),
                    Boolean.valueOf(reserva.get("pagado")),
                    new BookingDates(reserva.get("fechaInicio"), reserva.get("fechaFin")),
                    reserva.get("adicionales")
                ));
        }

        givenThat(actor).wasAbleTo(
            CrearMultplesBookings.conBookings(bookings)
        );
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
        then(actor).should(
                seeThat("codigo de respuesta", ObtenerStatus.value(), equalTo(200))
        );
    }

    @Then("los datos de la reserva numero {int} no han cambiado")
    public void los_datos_de_la_reserva_numero_no_han_cambiado(int numeroReserva) {
        givenThat(actor).wasAbleTo(
                ConsultarBooking.byId(actor.recall("bookingId" + numeroReserva))
        );
        Booking datosReserva = actor.recall("response" + numeroReserva);

        then(actor).should(
                seeThat("El nombre de la reserva", 
                    ObtenerCampo.llamado("firstname"), equalTo(datosReserva.getFirstname())),
                seeThat("El apellido de la reserva",
                    ObtenerCampo.llamado("lastname"), equalTo(datosReserva.getLastname())),
                seeThat("El precio total de la reserva", 
                    ObtenerCampo.llamado("totalprice"), equalTo(String.valueOf(datosReserva.getTotalprice()))),
                seeThat("El depósito pagado de la reserva",
                    ObtenerCampo.llamado("depositpaid"), equalTo(String.valueOf(datosReserva.getDepositpaid()))),
                seeThat("La fecha de entrada de la reserva",
                    ObtenerCampo.llamado("bookingdates.checkin"), equalTo(datosReserva.getBookingdates().getCheckin())),
                seeThat("La fecha de salida de la reserva",
                    ObtenerCampo.llamado("bookingdates.checkout"), equalTo(datosReserva.getBookingdates().getCheckout())),
                seeThat("Los Adicionales de la reserva",
                    ObtenerCampo.llamado("additionalneeds"), equalTo(datosReserva.getAdditionalneeds()))
        );
    }

    @Then("los datos de la reserva numero {int} han cambiado")
    public void los_datos_de_la_reserva_numero_han_cambiado(int numeroReserva) {
        givenThat(actor).wasAbleTo(
                ConsultarBooking.byId(actor.recall("bookingId" + numeroReserva))
        );
        Booking datosReserva = actor.recall("response" + numeroReserva);
        
        then(actor).should(
                seeThat("El nombre de la reserva", 
                    ObtenerCampo.llamado("firstname"), not(equalTo(datosReserva.getFirstname()))),
                seeThat("El apellido de la reserva",
                    ObtenerCampo.llamado("lastname"), not(equalTo(datosReserva.getLastname()))),
                seeThat("El precio total de la reserva", 
                    ObtenerCampo.llamado("totalprice"), not(equalTo(String.valueOf(datosReserva.getTotalprice())))),
                seeThat("El depósito pagado de la reserva",
                    ObtenerCampo.llamado("depositpaid"), not(equalTo(String.valueOf(datosReserva.getDepositpaid())))),
                seeThat("La fecha de entrada de la reserva",
                    ObtenerCampo.llamado("bookingdates.checkin"), not(equalTo(datosReserva.getBookingdates().getCheckin()))),
                seeThat("La fecha de salida de la reserva",
                    ObtenerCampo.llamado("bookingdates.checkout"), not(equalTo(datosReserva.getBookingdates().getCheckout()))),
                seeThat("Los Adicionales de la reserva",
                    ObtenerCampo.llamado("additionalneeds"), not(equalTo(datosReserva.getAdditionalneeds())))
        );
    }

    @When("elimino las reservas creadas")
    public void elimino_las_reservas_creadas() {
        Set<Integer> numeroReservas = actor.recall("numeroReservas");
        for(int numeroReserva : numeroReservas) {
            givenThat(actor).wasAbleTo(
                EliminarBooking.conBookingId(
                    actor.recall("bookingId" + numeroReserva)
                )
            );
        }
    }

    @Then("las reservas no existen")
    public void las_reservas_no_existen() {
        Set<Integer> numeroReservas = actor.recall("numeroReservas");
        for(int numeroReserva : numeroReservas) {
            int bookingId = actor.recall("bookingId" + numeroReserva);
            givenThat(actor).wasAbleTo(
                ConsultarBooking.byId(bookingId)
            );
            then(actor).should(
                seeThat("La Reserva no existe",
                    ObtenerLaReservaNoExiste.value(), equalTo(true)));
        }
    }
}
