package co.com.certificacion.orange.automatizacion.tasks;


import co.com.certificacion.orange.automatizacion.models.Login;
import co.com.certificacion.orange.automatizacion.page.Orange;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import org.htmlunit.xpath.operations.Or;


public class IniciarSesion implements Task {



    @Override
    public <T extends Actor> void performAs(T theActor) {
        String usuario = theActor.recall("usuario");
        String password = theActor.recall("password");

        theActor.attemptsTo(Enter.theValue(usuario).into(Orange.USERNAME),
               Enter.theValue(password).into(Orange.PASSWORD),
               Click.on(Orange.LOGIN));
    }

    public static IniciarSesion Enorange(){
        return Tasks.instrumented(IniciarSesion.class);
    }
}
