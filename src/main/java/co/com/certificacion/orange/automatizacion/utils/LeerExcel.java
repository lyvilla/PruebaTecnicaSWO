package co.com.certificacion.orange.automatizacion.utils;
import co.com.certificacion.orange.automatizacion.models.Datos;
import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Locale;


public class LeerExcel {


    public static Datos leerDatos() {
        String street_1 = "";
        String street_2 = "";
        String city = "";
        String state = "";
        String postal_code = "";
        String home = "";
        String mobile = "";

        String resourcePath = "datosFormulario.xlsx";

        try (InputStream fis = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(resourcePath)) {

            if (fis == null) {
                throw new IllegalArgumentException("No se encontró el recurso en el classpath: " + resourcePath);
            }

            try (Workbook workbook = WorkbookFactory.create(fis)) {
                Sheet sheet = workbook.getSheetAt(0);
                if (sheet == null) {
                    throw new IllegalStateException("El libro no tiene hojas (sheet 0 es null).");
                }

                DataFormatter formatter = new DataFormatter();
                FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();

                for (int r = sheet.getFirstRowNum(); r <= sheet.getLastRowNum(); r++) {
                    Row row = sheet.getRow(r);
                    if (row == null) continue;

                    Cell keyCell = row.getCell(0);   // A: clave
                    Cell valueCell = row.getCell(1); // B: valor
                    if (keyCell == null || valueCell == null) continue;

                    String key = formatter.formatCellValue(keyCell, evaluator).trim();
                    String value = formatter.formatCellValue(valueCell, evaluator).trim();

                    String k = key.toLowerCase(Locale.ROOT).trim();
                    switch (k) {
                        case "street_1":     street_1 = value; break;
                        case "street_2":     street_2 = value; break;
                        case "city":         city = value; break;
                        case "state":        state = value; break;
                        case "postal_code":  postal_code = value; break;
                        case "home":      home = value;break;
                        case "mobile":      mobile=value;break;

                        default: break;
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo Excel ('" + resourcePath + "'): " + e.getMessage(), e);
        }

        return new Datos(street_1, street_2, city, state, postal_code, home, mobile);
    }


}

