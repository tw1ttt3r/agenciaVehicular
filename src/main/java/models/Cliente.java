package models;

import contratos.Identificador;
import utils.Fechas;

import java.sql.Timestamp;
import java.util.List;

public class Cliente implements Identificador {

    private int id;
    private String nombre;
    private String direccion;
    private String email;
    private Timestamp registro;
    private List<String> vehiculos;

    public Cliente(String nombre, String direccion, String email) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.email = email;
        registro = new Timestamp(System.currentTimeMillis());
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return """
                Identificador: %s
                Nombre: %s
                Direccion: %s
                Correo Electronico: %s
                Fecha de registro: %s
                Vehiculos adquiridos: %s
                """.formatted(id, nombre, direccion, email, Fechas.fortamoFechaDDMMYYYY(registro), vehiculos.size());
    }

}
