package co.com.certificacion.orange.automatizacion.models;

public class Datos {


    private final String street_1;
    private final String   street_2;
    private final String city;
    private final String state;
    private final String postal_code;
    private final String home;
    private final String mobile;


    public Datos(String street_1, String street_2, String city, String state, String postal_code, String home, String mobile) {
        this.street_1 = street_1;
        this.street_2=street_2;
        this.city = city;
        this.state = state;
        this.postal_code = postal_code;
        this.home=home;
        this.mobile=mobile;
    }

    public String getStreet_1() { return street_1; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getPostal_code() { return postal_code; }

    public String getHome() {
        return home;
    }

    public String getStreet_2() {
        return street_2;
    }

    public String getMobile() {
        return mobile;
    }
}
