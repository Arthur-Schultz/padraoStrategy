package hamburgueria.strategy;

public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido();

        pedido.pagarPix(100);
        System.out.println("Pix: " + pedido.getValorFinal());

        pedido.pagarCartao(100);
        System.out.println("Cartão: " + pedido.getValorFinal());

        pedido.pagarDinheiro(100);
        System.out.println("Dinheiro: " + pedido.getValorFinal());

        pedido.pagarVale(100);
        System.out.println("Vale: " + pedido.getValorFinal());
    }
}