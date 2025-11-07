package Command;
public class ComandoProcesarCompra implements Comando {
    private Compra compra;
    public ComandoProcesarCompra(Compra compra) {
        this.compra = compra;
    }
    @Override
    public String ejecutar() {
        return compra.procesarCompra();
    }
}