public class CalcularEnvio {

    private EstrategiaDeEnvios estrategia;

    public CalcularEnvio(EstrategiaDeEnvios estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(Pedido pedido) {
        return estrategia.calcularCosto(pedido);
    }

}