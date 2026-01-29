package interactions;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import io.restassured.builder.RequestSpecBuilder;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;

public class AutenticarRequests implements Interaction {

    private final String token;

    public AutenticarRequests(String token) {
        this.token = token;
    }

    public static AutenticarRequests conToken(String token) {
        return instrumented(AutenticarRequests.class, token);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        SerenityRest.setDefaultRequestSpecification(
            new RequestSpecBuilder()
                .addCookie("token", token)
                .build()
        );
    }
}