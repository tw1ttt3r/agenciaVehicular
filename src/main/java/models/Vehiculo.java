package models;

import contratos.Identificador;
import utils.Fechas;

import java.sql.Timestamp;

public class Vehiculo implements Identificador {

    private int id;
    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private String transmision;
    private double precio;
    private boolean activo;
    private Timestamp registro;

    public Vehiculo(String marca, String modelo, int anio, String color, String transmision, double precio, boolean activo ) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.transmision = transmision;
        this.precio = precio;
        this.activo = activo;
        registro = new Timestamp(System.currentTimeMillis());
    }

    public void setActivo(boolean estatus) {
        activo = estatus;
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
                Datos del vehiculo
                Marca: %s
                Modelo: %s
                Año: %s
                Color: %s
                Transmision: %s
                Precio: %s
                Estatus: %s
                Registro: %s
                """.formatted(marca, modelo, anio, color, transmision, precio, activo ? "Disponible" : "No Disponible", Fechas.fortamoFechaDDMMYYYY(registro));
    }
}
