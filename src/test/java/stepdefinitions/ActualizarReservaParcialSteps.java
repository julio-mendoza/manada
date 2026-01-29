package stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.givenThat;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.GivenWhenThen.then;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.not;

import java.util.HashSet;
import java.util.Set;

import org.json.JSONObject;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import models.Booking;
import net.serenitybdd.screenplay.Actor;
import questions.ObtenerCampo;
import questions.ObtenerStatus;
import tasks.ActualizarBookingParcial;
import tasks.request.RequestActualizacionParcial;

public class ActualizarReservaParcialSteps {

    private Actor actor;
    private String[] camposBooking = {
        "firstname",
        "lastname",
        "totalprice",
        "depositpaid",
        "bookingdates.checkin",
        "bookingdates.checkout",
        "additionalneeds"
    };    

    @When("actualizo parcialmente la reserva con datos del archivo {string}")
    public void actualizo_parcialmente_la_reserva_con_datos_del_archivo(String filePath) {
        actor = CrearReserva.actor;
        actor.attemptsTo(RequestActualizacionParcial.desdeArchivo(filePath));
        givenThat(actor).wasAbleTo(
            ActualizarBookingParcial.withData(
                actor.recall("bookingId"),
                actor.recall("actualizacionParcialRequestBody"))
        );
    }

    @Then("la reserva se actualiza parcialmente")
    public void la_reserva_se_actualiza_parcialmente() {
        actor = CrearReserva.actor;
        then(actor).should(
                seeThat("codigo de respuesta", ObtenerStatus.value(), equalTo(200))
        );
    }

    @Then("los campos actualizados son correctos")
    public void los_campos_actualizados_son_correctos() {
        actor = CrearReserva.actor;
        JSONObject actulizacionParcialRq = actor.recall("actualizacionParcialRequestBody");

        String[] camposActualizados = JSONObject.getNames(actulizacionParcialRq);

        for (String campoActualizado : camposActualizados) {
            then(actor).should(
                seeThat("El campo de la reserva: " + campoActualizado, 
                    ObtenerCampo.llamado(campoActualizado), equalTo(String.valueOf(actulizacionParcialRq.get(campoActualizado))))
            );
        }
    }

    @Then("los campos no actualizados permanecen iguales")
    public void los_campos_no_actualizados_permanecen_iguales() {
        actor = CrearReserva.actor;
        JSONObject datosReserva = new JSONObject((Booking) actor.recall("datosReserva"));
        JSONObject actulizacionParcialRq = actor.recall("actualizacionParcialRequestBody");
        String[] camposActualizados = JSONObject.getNames(actulizacionParcialRq);

        Set<String> camposNoActualizados = Set.of(camposActualizados);
        Set<String> camposSinActualizar = new HashSet<>(Set.of(camposBooking));
        camposSinActualizar.removeAll(camposNoActualizados);

        JsonPath datosReservaJson = JsonPath.from(datosReserva.toString());
        for (String campoSinActualizar : camposSinActualizar) {
            then(actor).should(
                seeThat("El campo de la reserva: " + campoSinActualizar, 
                    ObtenerCampo.llamado(campoSinActualizar), 
                    equalTo(datosReservaJson.getString(campoSinActualizar)))
            );
        }

        for (String campoActualizado : camposActualizados) {
            then(actor).should(
                seeThat("El campo de la reserva: " + campoActualizado, 
                    ObtenerCampo.llamado(campoActualizado), 
                    not(equalTo(datosReservaJson.getString (campoActualizado))))
            );
        }
    }
}
