package co.com.certificacion.orange.automatizacion.tasks;

import co.com.certificacion.orange.automatizacion.page.Informacion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;


import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IraDatos implements Task {

    @Override
    public <T extends Actor> void performAs(T theActor) {
        theActor.attemptsTo(Click.on(Informacion.MY_INFO),
                Click.on(Informacion.CONTACT_DETAILS));
    }
    public static IraDatos deContacto() {
        return instrumented(IraDatos.class);
    }
}
