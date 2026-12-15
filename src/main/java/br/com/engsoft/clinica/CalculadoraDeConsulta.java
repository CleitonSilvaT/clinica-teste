package br.com.engsoft.clinica;

public class CalculadoraDeConsulta {

    public static final double VALOR_BASE = 200.0;

    public double calcularValor(TipoConsulta tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de consulta é obrigatório");
        }
        return VALOR_BASE * (1 - tipo.getDesconto() / 100);
    }

    public boolean ehGratuita(TipoConsulta tipo) {
        return calcularValor(tipo) == 0.0;
    }

    public ResumoDaConsulta resumir(TipoConsulta tipo) {
        double valorFinal = calcularValor(tipo);
        return new ResumoDaConsulta(tipo, VALOR_BASE, VALOR_BASE - valorFinal, valorFinal);
    }
}
