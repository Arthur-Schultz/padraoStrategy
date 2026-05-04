package hamburgueria.strategy;

public class Pagamento {

    private float valor;
    private float taxa;

    public Pagamento(float valor, float taxa) {
        this.valor = valor;
        this.taxa = taxa;
    }

    public float calcular(OperacaoPagamento operacao) {
        return operacao.calcular(valor, taxa);
    }
}