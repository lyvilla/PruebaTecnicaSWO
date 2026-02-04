package co.com.certificacion.orange.automatizacion.utils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class LeerTXT {
    // Método estático para poder llamarlo directamente
    public static Map<String, String> obtenerCredenciales(String rutaArchivo) {
        Map<String, String> credenciales = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("=");
                if (partes.length == 2) {
                    credenciales.put(partes[0].trim(), partes[1].trim());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return credenciales;
    }

}
