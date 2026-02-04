package co.com.certificacion.orange.automatizacion.page;

import net.serenitybdd.screenplay.targets.Target;

public class Informacion {

    public static final Target MY_INFO= Target.the("Dar clic en la opcion My info")
            .locatedBy("//*[@id='app']/div[1]/div[1]/aside/nav/div[2]/ul/li[6]/a/span");

    public static final Target CONTACT_DETAILS= Target.the("Dar clic en la opcion contact details")
            .locatedBy("//*[@id='app']/div[1]/div[2]/div[2]/div/div/div/div[1]/div[2]/div[2]/a");
}
