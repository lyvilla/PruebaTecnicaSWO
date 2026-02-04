package co.com.certificacion.orange.automatizacion.page;

import net.serenitybdd.screenplay.targets.Target;

public class DatosDeContacto {

    public static final Target STREET_1= Target.the("Diligenciar el campo Street 1")
            .locatedBy("//div[@class='oxd-form-row'][1]/div/div[1]/div/div/input");

    public static final Target STREET_2= Target.the("Diligenciar el campo Street 2")
            .locatedBy("//div[@class='oxd-form-row'][1]/div/div[2]/div/div/input");

    public static final Target CITY= Target.the("Diligenciar el campo City")
            .locatedBy("//div[@class='oxd-form-row'][1]/div/div[3]/div/div/input");

    public static final Target STATE= Target.the("Diligenciar el campo State")
            .locatedBy("//div[@class='oxd-form-row'][1]/div/div[4]/div/div/input");

    public static final Target POSTAL_CODE= Target.the("Diligenciar el campo Postal code")
            .locatedBy("//div[@class='oxd-form-row'][1]/div/div[5]/div/div/input");

    public static final Target HOME= Target.the("Diligenciar el campo Home")
            .locatedBy("//div[@class='oxd-form-row'][2]/div/div[1]/div/div/input");

    public static final Target SAVE= Target.the("Dar clic en el campo Save")
            .locatedBy("//*[@id='app']/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[4]/button");

    public static final Target MOBILE= Target.the("Diligenciar el campo Mobile")
            .locatedBy("//div[@class='oxd-form-row'][2]/div/div[2]/div/div/input");



}

