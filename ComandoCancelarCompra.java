package Command;
public class ComandoCancelarCompra implements Comando {
    private Compra compra;
    public ComandoCancelarCompra(Compra compra) {
        this.compra = compra;
    }
    @Override
    public String ejecutar() {
        return compra.cancelarCompra();
    }
}