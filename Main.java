package Command;
public class Main {
    public static void main(String[] args) {
        Entrada entrada = new Entrada();
        Salida salida = new Salida();
        GestorDeCompras gestor = new GestorDeCompras();
        String producto = entrada.capturar("Ingrese el nombre del producto:");
        double saldoComprador = Double.parseDouble(entrada.capturar("Ingrese el saldo del comprador:"));
        Compra compra = new Compra(producto, saldoComprador);
        Comando comandoProcesar = new ComandoProcesarCompra(compra);
        Comando comandoCancelar = new ComandoCancelarCompra(compra);
        String opcion = entrada.capturar("Desea procesar (P) o cancelar (C) la compra?");
        if (opcion.equalsIgnoreCase("P")) {
            gestor.setComando(comandoProcesar);
        } else if (opcion.equalsIgnoreCase("C")) {
            gestor.setComando(comandoCancelar);
        } else {
            salida.mostrarMensaje("Opcion no valida.");
            return;
        }
        String resultado = gestor.ejecutarComando();
        salida.mostrarMensaje(resultado);
    }
}