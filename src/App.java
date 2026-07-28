public class App {

    public static void main(String[] args) {

   
       Pedido pedido = new Pedido(50);

      EstrategiaDeEnvios estandar = new EnvioEstandar();

      CalcularEnvio calculador = new CalcularEnvio(estandar);

      System.out.println(calculador.calcular(pedido));

       calculador = new CalcularEnvio(new EnvioExpress());
      System.out.println(calculador.calcular(pedido));

      calculador = new CalcularEnvio(new EnvioInternacional());
      System.out.println(calculador.calcular(pedido));

      calculador = new CalcularEnvio(new EnvioPorDron());
     System.out.println(calculador.calcular(pedido));
    }
}