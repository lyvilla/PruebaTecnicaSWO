package co.com.certificacion.orange.automatizacion.page;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")

public class Orange extends PageObject {

    public static final Target USERNAME= Target.the("Diligenciar el campo username")
            .locatedBy("//*[@name='username']");

    public static final Target PASSWORD= Target.the("Diligenciar el campo password")
                .locatedBy("//*[@name='password']");

    public static final Target LOGIN= Target.the("Clic en el botón Login")
            .locatedBy("//*[@id='app']/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");



}
