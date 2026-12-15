package br.com.engsoft.clinica;

public record ResumoDaConsulta(TipoConsulta tipo, double valorBase, double desconto, double valorFinal) {
}
