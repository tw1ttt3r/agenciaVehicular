package models;

import contratos.Identificador;
import utils.Fechas;

import java.sql.Timestamp;

public class Venta implements Identificador {

    private int id;
    private int noEmpleado;
    private int noCliente;
    private int noVehiculo;
    private Timestamp registro;
    private double total;
    private String comentarios;
    private double iva;
    private double precio;

    public Venta(int noEmpleado, int noCliente, int noVehiculo, String comentarios, double precio) {
        this.noCliente = noCliente;
        this.noEmpleado = noEmpleado;
        this.noVehiculo = noVehiculo;
        this.comentarios = comentarios;
        this.registro = new Timestamp(System.currentTimeMillis());
        this.precio = precio;
        this.calculaTotal();
    }

    private void calculaTotal() {
        iva = precio * 0.16;
        total = precio + iva;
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
                Detalle de la venta
                Fecha de venta; %s
                Folio de la venta: %s
                NoEmpleado: %s
                NoCliente: %s
                Precio: %s
                IVA: %s
                Total: %s
                Comentario: %s
                """.formatted(Fechas.fortamoFechaDDMMYYYY(registro), id, noEmpleado, noCliente, precio, iva, total, comentarios);
    }

}
