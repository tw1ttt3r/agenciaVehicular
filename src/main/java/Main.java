import excepciones.NotNullValueException;
import models.Agencia;
import models.Vendedor;
import utils.Fechas;

public class Main {
    public static void main(String[] args) {
        // registrar clientes
        // registrar automoviles
        // registrar vendedores
        // registrar ventas

        Agencia a = new Agencia("El carrito feliz");
        Vendedor v1 = new Vendedor("Pedrito", "");
        try {
            a.nuevoRegistro(v1);
        } catch (NotNullValueException e) {
            System.out.println(e.getMessage());
        }
    }
}
