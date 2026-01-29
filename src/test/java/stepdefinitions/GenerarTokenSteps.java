package stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static org.hamcrest.CoreMatchers.equalTo;

import interactions.AutenticarRequests;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import questions.ObtenerStatus;
import tasks.GenerarToken;

public class GenerarTokenSteps {
    private Actor actor;

    private String usuario = null;
    private String password = null;

    @Given("tengo un usuario y contraseña para autenticación:")
    public void tengo_un_usuario_y_contraseña_para_autenticación(io.cucumber.datatable.DataTable dataTable) {
        var datosAuth = dataTable.asMaps(String.class, String.class);
        this.usuario = datosAuth.get(0).get("usuario");
        this.password = datosAuth.get(0).get("password");
    }

    @When("genero un token de autenticación desde {string}")
    public void genero_un_token_de_autenticación_en_el_path(String authPath) {
        this.actor = CrearReserva.actor;
        givenThat(this.actor).wasAbleTo(
            GenerarToken.conDatos(authPath, this.usuario, this.password));
    }

    @Then("el token se genera correctamente")
    public void el_token_se_genera_correctamente() {
        then(actor).should(
                seeThat("codigo de respuesta",
                    ObtenerStatus.value(), equalTo(200))
        );
    }

    @Then("guardo el token generado")
    public void guardo_el_token_generado() {
        // Guardar el token para pruebas posteriores
        String token = ((Response) actor.recall("tokenResponse"))
            .jsonPath().getString("token");
        actor.attemptsTo(
            AutenticarRequests.conToken(token)
        );
    }
    
}
