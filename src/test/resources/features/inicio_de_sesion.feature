#language: es
#Author: lisney villa

Característica: : Inicio de sesión con credenciales externas
Como usuario de pruebas automatizadas
Quiero iniciar sesión en la aplicación Orange
Usando credenciales almacenadas en un archivo de texto
Para validar que el sistema permite el acceso

  Antecedentes:
Dado que el 'Usuario' abre la pagina de inicio de sesion
Y inicia sesion con las credenciales del archivo de texto


  Escenario: Enviar formulario con datos válidos
    Dado que el usuario se dirige a la opcion datos de contacto
    Cuando el usuario diligencia el formulario
    Entonces deberia ver la confirmacion de envio

