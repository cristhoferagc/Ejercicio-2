public class EnvioPorDron implements EstrategiaDeEnvios {

 @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getPeso() * 8.0 + 30.0;

}
}