public class EnvioInternacional implements EstrategiaDeEnvios {

    @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getPeso() * 5 + 20;
    }

}