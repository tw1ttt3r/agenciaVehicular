package utils;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Fechas {

    private Fechas() {}

    public static String fortamoFechaDDMMYYYY(Timestamp t) {
        LocalDateTime ldt = t.toLocalDateTime();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return ldt.format(f);
    }

}
