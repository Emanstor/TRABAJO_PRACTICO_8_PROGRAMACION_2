import java.util.*;
public class Pedido implements Pagable {
    private List<Producto> productos = new ArrayList<>();
    private Cliente cliente;
    private String estado;
    public Pedido(Cliente cliente) { this.cliente = cliente; }
    public void agregarProducto(Producto p) { productos.add(p); }
    @Override public double calcularTotal() {
        double total = 0; for (Producto p : productos) total += p.calcularTotal(); return total;
    }
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado; cliente.notificar("El pedido cambió de estado a: " + nuevoEstado);
    }
}
