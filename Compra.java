package Command;
public class Compra {
    private String producto;
    private double saldoComprador;
    private static final double precioUnitario = 50000;
    public Compra(String producto, double saldoComprador) {
        this.producto = producto;
        this.saldoComprador = saldoComprador;
    }
    public String procesarCompra() {
        if (saldoComprador >= precioUnitario) {
            return "Compra realizada con exito: " + producto;
        }
        return "Saldo insuficiente para comprar " + producto;
    }
    public String cancelarCompra() {
        return "La compra de " + producto + " ha sido cancelada.";
    }
}