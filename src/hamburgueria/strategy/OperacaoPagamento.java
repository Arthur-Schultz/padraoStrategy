package hamburgueria.strategy;

public interface OperacaoPagamento {

    float calcular(float valor, float taxa);
}