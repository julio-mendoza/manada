package interactions;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;

public class GuardarToken implements Interaction {

    private final String token;

    public GuardarToken(String token) {
        this.token = token;
    }

    public static GuardarToken conToken(String token) {
        return instrumented(GuardarToken.class, token);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember("authToken", token);
    }
}