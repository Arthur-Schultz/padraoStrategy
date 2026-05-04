package hamburgueria.strategy;

public class PagamentoCartao implements OperacaoPagamento {

    public float calcular(float valor, float taxa) {
        return valor * 1.05f;
    }
}