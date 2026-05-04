package hamburgueria.strategy;

public class PagamentoVale implements OperacaoPagamento {

    public float calcular(float valor, float taxa) {
        return valor * 0.98f;
    }
}