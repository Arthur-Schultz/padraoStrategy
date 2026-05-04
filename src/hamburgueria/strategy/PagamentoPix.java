package hamburgueria.strategy;

public class PagamentoPix implements OperacaoPagamento {

    public float calcular(float valor, float taxa) {
        return valor * 0.95f;
    }
}