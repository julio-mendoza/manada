package tasks;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import org.json.JSONObject;

public class GenerarToken implements Task{
    private String authPath;
    private String usuario;
    private String password;

    public GenerarToken(String authPath, String usuario, String password) {
        this.authPath = authPath;
        this.usuario = usuario;
        this.password = password;
    }

    public static Performable conDatos(String authPath, String usuario, String password) {
        return instrumented(GenerarToken.class, authPath, usuario, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        JSONObject authBody = new JSONObject();
        authBody.put("username", usuario);
        authBody.put("password", password);
        actor.attemptsTo(
            Post.to(authPath)
                .with(request -> request
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .body(authBody.toString())
                    .log().all()
                )
        );
        actor.remember("tokenResponse", SerenityRest.lastResponse());
    }

    @Override
    public String toString() {
        return "Ejecuta un POST en el recurso " + authPath;
    }
}
