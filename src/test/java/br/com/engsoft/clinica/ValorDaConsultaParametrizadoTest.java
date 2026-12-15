package br.com.engsoft.clinica;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Valor da consulta por tipo")
@Tag("cobranca")
class ValorDaConsultaParametrizadoTest {

    private final CalculadoraDeConsulta calculadora = new CalculadoraDeConsulta();

    @ParameterizedTest(name = "{0} custa R$ {1}")
    @CsvSource({
        "PARTICULAR, 200.0",
        "CONVENIO,   140.0",
        "RETORNO,      0.0"
    })
    @DisplayName("Valor cobrado por tipo de consulta")
    void valorCobradoPorTipo(TipoConsulta tipo, double valorEsperado) {
        assertEquals(valorEsperado, calculadora.calcularValor(tipo), 0.001);
    }

    @ParameterizedTest(name = "{0} não tem valor negativo")
    @EnumSource(TipoConsulta.class)
    @DisplayName("Nenhum tipo de consulta tem valor negativo")
    void nenhumTipoTemValorNegativo(TipoConsulta tipo) {
        assertTrue(calculadora.calcularValor(tipo) >= 0);
    }

    @ParameterizedTest(name = "{0} não é gratuita")
    @ValueSource(strings = {"PARTICULAR", "CONVENIO"})
    @DisplayName("Consultas pagas não são gratuitas")
    void consultasPagasNaoSaoGratuitas(TipoConsulta tipo) {
        assertFalse(calculadora.ehGratuita(tipo));
    }
}
