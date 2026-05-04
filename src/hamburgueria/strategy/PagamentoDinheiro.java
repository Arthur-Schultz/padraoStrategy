package hamburgueria.strategy;

public class PagamentoDinheiro implements OperacaoPagamento {

    public float calcular(float valor, float taxa) {
        return valor;
    }
}