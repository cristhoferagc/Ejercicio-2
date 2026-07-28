public class EnvioEstandar implements EstrategiaDeEnvios {

 
   @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getPeso() * 1.5;
    }
}