package co.com.certificacion.orange.automatizacion.tasks;


import static net.serenitybdd.screenplay.Tasks.instrumented;
import java.util.Map;

import co.com.certificacion.orange.automatizacion.utils.LeerTXT;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;


public class LeerCredenciales implements Task {


    private static final String RUTA_ARCHIVO = "src/test/resources/usuario.txt";



    @Override
    public <T extends Actor> void performAs(T actor) {
        Map<String, String> credenciales = LeerTXT.obtenerCredenciales(RUTA_ARCHIVO);
        actor.remember("usuario", credenciales.get("usuario"));
        actor.remember("password", credenciales.get("password"));
    }

    public static LeerCredenciales desdeElArchivo() {
        return instrumented(LeerCredenciales.class);
    }


}
