public class EnvioExpress implements EstrategiaDeEnvios {

      @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getPeso() * 2.5 + 5.0;
    }

}