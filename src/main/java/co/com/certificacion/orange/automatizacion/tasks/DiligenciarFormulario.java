package co.com.certificacion.orange.automatizacion.tasks;


import co.com.certificacion.orange.automatizacion.models.Datos;
import co.com.certificacion.orange.automatizacion.page.DatosDeContacto;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;


import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DiligenciarFormulario implements Task{



    @Override
    public <T extends Actor> void performAs(T actor) {

        Datos datos = actor.recall("datosFormulario");
        if (datos == null) {
            throw new IllegalStateException("No hay 'datosFormulario' en memoria. Ejecuta CargarDatosDeExcel primero.");
        }


        actor.attemptsTo(
                Enter.theValue(datos.getStreet_1()).into(DatosDeContacto.STREET_1),
                Enter.theValue(datos.getStreet_2()).into(DatosDeContacto.STREET_2),
                Enter.theValue(datos.getCity()).into(DatosDeContacto.CITY),
                Enter.theValue(datos.getState()).into(DatosDeContacto.STATE),
                Enter.theValue(datos.getPostal_code()).into(DatosDeContacto.POSTAL_CODE),
               Enter.theValue(datos.getHome()).into(DatosDeContacto.HOME),
               Enter.theValue(datos.getMobile()).into(DatosDeContacto.MOBILE),
               Click.on(DatosDeContacto.SAVE)
        );
    }


    public static DiligenciarFormulario conDatos() {
        return instrumented(DiligenciarFormulario.class);
    }


}
