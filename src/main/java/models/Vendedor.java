package models;

import contratos.Identificador;
import utils.Fechas;

import java.sql.Timestamp;

public class Vendedor implements Identificador {

    private int id;
    private String nombre;
    private String email;
    private Timestamp registro;
    private int noEmpleado;
    private Timestamp ultimaVenta;

    public Vendedor(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
        registro = new Timestamp(System.currentTimeMillis());
    }

    public void setNoEmpleado(int noEmpleado) {
        this.noEmpleado = noEmpleado;
    }

    public void setUltimaVenta() {
        ultimaVenta = new Timestamp(System.currentTimeMillis());
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return """
                Identificador: %s
                NoEmpleado: %s
                Nombre: %s
                Registro: %s
                Ultima Venta Registrada: %s
                """.formatted(id, noEmpleado, nombre, Fechas.fortamoFechaDDMMYYYY(registro), Fechas.fortamoFechaDDMMYYYY(ultimaVenta));
    }
}
