package hamburgueria.strategy;

public class Pedido {

    private float valorFinal;

    public float getValorFinal() {
        return valorFinal;
    }

    public void pagarPix(float valor) {
        Pagamento pagamento = new Pagamento(valor, 0);
        this.valorFinal = pagamento.calcular(new PagamentoPix());
    }

    public void pagarCartao(float valor) {
        Pagamento pagamento = new Pagamento(valor, 0);
        this.valorFinal = pagamento.calcular(new PagamentoCartao());
    }

    public void pagarDinheiro(float valor) {
        Pagamento pagamento = new Pagamento(valor, 0);
        this.valorFinal = pagamento.calcular(new PagamentoDinheiro());
    }

    public void pagarVale(float valor) {
        Pagamento pagamento = new Pagamento(valor, 0);
        this.valorFinal = pagamento.calcular(new PagamentoVale());
    }
}