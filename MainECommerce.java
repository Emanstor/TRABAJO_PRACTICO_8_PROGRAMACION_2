public class MainECommerce {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Emanuel");
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(new Producto("Mouse", 5000));
        pedido.agregarProducto(new Producto("Teclado", 8000));
        System.out.println("Total del pedido: $" + pedido.calcularTotal());
        pedido.cambiarEstado("Procesando");
        TarjetaCredito tc = new TarjetaCredito();
        double totalConDescuento = tc.aplicarDescuento(pedido.calcularTotal());
        tc.procesarPago(totalConDescuento);
    }
}
