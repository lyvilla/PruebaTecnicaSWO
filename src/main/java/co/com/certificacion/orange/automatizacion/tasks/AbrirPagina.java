package co.com.certificacion.orange.automatizacion.tasks;

import co.com.certificacion.orange.automatizacion.page.Orange;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPagina implements Task {
    private Orange orange;

    @Override
    public <T extends Actor> void performAs(T theActor) {
        theActor.attemptsTo(Open.browserOn(orange));

    }
    public static AbrirPagina Orange(){
        return Tasks.instrumented(AbrirPagina.class);
    }
}
