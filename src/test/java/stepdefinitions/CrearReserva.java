package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Booking;
import models.BookingDates;
import net.serenitybdd.rest.Ensure;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import tasks.CrearBooking;
import tasks.request.RequestCrearBooking;

import java.util.List;
import java.util.Map;

//import static net.serenitybdd.rest.SerenityRest; // ¿Por qué no usar este?
import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import questions.ObtenerStatus;

public class CrearReserva {
    public static String urlBase = "";
    public static Actor actor;

    //Datos
    String nombre;
    String apellido;
    String precioTotal;
    String depositoPagado;
    String fechaInicio;
    String fechaFin;
    String adicional;

    //Datos respuesta
    static int bookingId;

    @Given("la URL base del sitio es {string}")
    public void la_url_base_del_sitio_es(String url) {
        urlBase = url;
    }

    @Given("tengo los datos solicitados:")
    public void tengo_los_datos_solicitados(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> detDatos = dataTable.asMaps(String.class, String.class);
        nombre = detDatos.get(0).get("nombre");
        apellido = detDatos.get(0).get("apellido");
        precioTotal = detDatos.get(0).get("precioTotal");
        depositoPagado = detDatos.get(0).get("pagado");
        fechaInicio = detDatos.get(0).get("fechaInicio");
        fechaFin = detDatos.get(0).get("fechaFin");
        adicional = detDatos.get(0).get("adicionales");

        BookingDates fechas = new BookingDates(fechaInicio, fechaFin);
        Booking datosReserva = new Booking(
                nombre, 
                apellido,
                Integer.valueOf(precioTotal),
                Boolean.valueOf(depositoPagado),
                fechas,
                adicional);
        actor = Actor.named(nombre).whoCan(CallAnApi.at(urlBase));
        actor.remember("datosReserva", datosReserva);
    }

    @When("creo la nueva reserva con los datos proporcionados")
    public void creo_la_nueva_reserva_con_los_datos_proporcionados() {
        // Write code here that turns the phrase above into concrete actions
        actor.attemptsTo(RequestCrearBooking.conDatos(nombre, apellido, Integer.valueOf(precioTotal), Boolean.valueOf(depositoPagado), fechaInicio, fechaFin, adicional));
        givenThat(actor).wasAbleTo(
                CrearBooking.withData(actor.recall("requestBody"))
        ); //Asigno el request y lo ejecuto
    }
    
    @Then("la reserva se crea correctamente")
    public void la_reserva_se_crea_correctamente() {
        then(actor).should(
                seeThat("codigo de respuesta", ObtenerStatus.value(), equalTo(200))
        );
    }

    @Then("guardo los datos de la reserva creada")
    public void guardo_los_datos_de_la_reserva_creada() {
        // Guardar el ID para pruebas posteriores
        bookingId = ((io.restassured.response.Response)actor.recall("lastResponse")).jsonPath().getInt("bookingid");
        actor.remember("bookingId", bookingId);
    }

    @Then("el código de reserva no es nulo")
    public void el_código_de_reserva_no_es_nulo() {
        Ensure.that("Booking ID no es nulo", response ->
                response.body("bookingid", notNullValue())
        );
    }

    @Then("los datos de la reserva son correctos")
    public void los_datos_de_la_reserva_son_correctos() {
        Ensure.that("El nombre coincide", response -> 
                response.body("booking.firstname", equalTo(nombre))
        );
        Ensure.that("El apellido coincide", response ->
                response.body("booking.lastname", equalTo(apellido))
        );
        Ensure.that("El precio total coincide", response ->
                response.body("booking.totalprice", equalTo(Integer.valueOf(precioTotal)))
        );
        Ensure.that("El depósito pagado coincide", response ->
                response.body("booking.depositpaid", equalTo(Boolean.valueOf(depositoPagado)))
        );
        Ensure.that("La fecha de inicio coincide", response ->
                response.body("booking.bookingdates.checkin", equalTo(fechaInicio))
        );
        Ensure.that("La fecha de fin coincide", response ->
                response.body("booking.bookingdates.checkout", equalTo(fechaFin))
        );
        Ensure.that("Las necesidades adicionales coinciden", response ->
                response.body("booking.additionalneeds", equalTo(adicional))
        );
    }
}
