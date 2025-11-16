package models;

import excepciones.NotNullValueException;
import org.jetbrains.annotations.NotNull;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Agencia {

    private String nombre;
    private Timestamp registro;
    private List<Cliente> clientes;
    private List<Vehiculo> vehiculos;
    private List<Vendedor> vendedores;
    private List<Venta> ventas;

    public Agencia(@NotNull String nombre) {
        this.nombre = nombre;
        this.registro = new Timestamp(System.currentTimeMillis());
        clientes = new ArrayList<>();
        vehiculos = new ArrayList<>();
        vendedores = new ArrayList<>();
        ventas = new ArrayList<>();
        System.out.println("Bienvenido a %s".formatted(nombre));
    }

    public void nuevoRegistro(@NotNull Vendedor v) throws NotNullValueException {
        if (v.getEmail().isEmpty()) {
            throw new NotNullValueException("Debes proporcionar el correl Electronico del vendedor");
        }

        v.setId(vendedores.size() + 1);
        vendedores.add(v);
    }

    public void nuevoRegistro(@NotNull Cliente c) {
        c.setId(clientes.size() + 1);
        clientes.add(c);
    }

    public void nuevoRegistro(@NotNull Vehiculo v) {
        v.setId(vehiculos.size() + 1);
        vehiculos.add(v);
    }

    public void nuevoRegistro(@NotNull Venta v) {
        v.setId(ventas.size() + 1);
        ventas.add(v);
    }
}
