package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Booking;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import questions.ObtenerCampo;
import questions.ObtenerStatus;
import tasks.ConsultarBooking;

import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class ConsultarReserva {
    String urlBase = "";
    Actor actor;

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

    @Given("que exite un usuario")
    public void que_exite_un_usuario() {
        // Write code here that turns the phrase above into concrete actions
        actor = Actor.named("Usuario").whoCan(CallAnApi.at(CrearReserva.urlBase));
    }

    @When("consulto la reserva creada")
    public void consulto_la_reserva_creada() {
        this.actor = CrearReserva.actor;
        givenThat(actor).wasAbleTo(
                ConsultarBooking.byId(actor.recall("bookingId"))
        ); //Asigno el request y lo ejecuto
    }


    @When("consulto la reserva con ID {string}")
    public void consulto_la_reserva_con_id(String id) {
        givenThat(actor).wasAbleTo(
                ConsultarBooking.byId(Integer.valueOf(id))
        ); //Asigno el request y lo ejecuto
    }

    @Then("la reserva se consulta correctamente")
    public void la_reserva_se_consulta_correctamente() {
        // Write code here that turns the phrase above into concrete actions
        then(actor).should(
                seeThat("codigo de respuesta", ObtenerStatus.value(), equalTo(200))
        );
    }

    @Then("los datos consultados de la reserva son correctos")
    public void los_datos_de_la_reserva_consultada_son_correctos() {
        Booking datosReserva = actor.recall("datosReserva");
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
}