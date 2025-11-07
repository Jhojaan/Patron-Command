package Command;
public class GestorDeCompras {
    private Comando comando;
    public void setComando(Comando comando) {
        this.comando = comando;
    }
    public String ejecutarComando() {
        return (comando != null) ? comando.ejecutar() : "No se ha asignado ningun comando.";
    }
}