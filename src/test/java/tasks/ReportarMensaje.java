package tasks;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

public class ReportarMensaje implements Task {

    private String mensaje;

    public ReportarMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public static ReportarMensaje conElMensaje(String mensaje) {
        return new ReportarMensaje(mensaje);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Serenity.recordReportData().withTitle("Mensaje").andContents(mensaje);
        System.out.println(mensaje);
    }    
}
