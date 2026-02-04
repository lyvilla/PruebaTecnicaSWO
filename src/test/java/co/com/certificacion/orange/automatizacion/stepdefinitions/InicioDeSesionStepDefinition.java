package co.com.certificacion.orange.automatizacion.stepdefinitions;


import co.com.certificacion.orange.automatizacion.tasks.*;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;


public class InicioDeSesionStepDefinition {

    @Dado("que el {string} abre la pagina de inicio de sesion")
    public void que_el_abre_la_pagina_de_inicio_de_sesion(String actor) {
        theActorCalled(actor).wasAbleTo(AbrirPagina.Orange());
    }
    @Dado("inicia sesion con las credenciales del archivo de texto")
    public void inicia_sesion_con_las_credenciales_del_archivo_de_texto() {
        theActorInTheSpotlight().attemptsTo(LeerCredenciales.desdeElArchivo(),
                IniciarSesion.Enorange());

    }
    @Dado("que el usuario se dirige a la opcion datos de contacto")
    public void que_el_usuario_se_dirige_a_la_opcion_datos_de_contacto() {
        theActorInTheSpotlight().attemptsTo(IraDatos.deContacto());
    }

    @Cuando("el usuario diligencia el formulario")
    public void el_usuario_diligencia_el_formulario() {


        //usuario.remember("datos", LectorDeDatos.obtenerDatos());

        theActorInTheSpotlight().attemptsTo(
                LeerDatosFormulario.desdeExcel());

        theActorInTheSpotlight().attemptsTo(
                DiligenciarFormulario.conDatos());

    }

    @Entonces("deberia ver la confirmacion de envio")
    public void deberia_ver_la_confirmacion_de_envio() {

    }

}
