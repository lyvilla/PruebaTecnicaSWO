package co.com.certificacion.orange.automatizacion.tasks;

import co.com.certificacion.orange.automatizacion.models.Datos;
import co.com.certificacion.orange.automatizacion.utils.LeerExcel;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Actor;


import static net.serenitybdd.screenplay.Tasks.instrumented;

public class LeerDatosFormulario implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {


        Datos datos = LeerExcel.leerDatos();
        actor.remember("datosFormulario", datos);



    }

    public static LeerDatosFormulario desdeExcel() {
        return instrumented(LeerDatosFormulario.class);
    }

}
