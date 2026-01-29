package tasks.request;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import org.json.JSONObject;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import utils.JSONReader;

public class RequestActualizacionParcial implements Task {

    private String filePath;

    public RequestActualizacionParcial(String filePath) {
        this.filePath = filePath;
    }

    public static RequestActualizacionParcial desdeArchivo(String filePath) {
        return instrumented(RequestActualizacionParcial.class, filePath);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        JSONObject requestBody = JSONReader.readFromFile(filePath);
        actor.remember("actualizacionParcialRequestBody", requestBody);
    }

    @Override
    public String toString() {
        return "Prepara el request de actualización parcial de la reserva desde el archivo: " + filePath;
    }

}
