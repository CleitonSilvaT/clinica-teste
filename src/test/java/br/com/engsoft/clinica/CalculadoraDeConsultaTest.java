package br.com.engsoft.clinica;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@DisplayName("Calculadora de consultas")
@Tag("cobranca")
class CalculadoraDeConsultaTest {

    private CalculadoraDeConsulta calculadora;

    @BeforeEach
    void criarCalculadora() {
        calculadora = new CalculadoraDeConsulta();
    }

    @Test
    @DisplayName("Convênio tem 30% de desconto: R$ 140,00")
    void consultaComConvenioTemDescontoDeTrintaPorCento() {
        assertEquals(140.0, calculadora.calcularValor(TipoConsulta.CONVENIO), 0.001,
                "Convênio deve ter 30% de desconto sobre R$ 200,00");
    }

    @Test
    @DisplayName("Retorno é gratuito")
    void consultaDeRetornoEhGratuita() {
        assertTrue(calculadora.ehGratuita(TipoConsulta.RETORNO),
                "Consulta de retorno deve ser gratuita");
    }

    @Test
    @DisplayName("Consulta particular não é gratuita")
    void consultaParticularNaoEhGratuita() {
        assertFalse(calculadora.ehGratuita(TipoConsulta.PARTICULAR));
    }

    @Test
    @DisplayName("Consulta sem tipo é recusada")
    void consultaSemTipoEhRecusada() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularValor(null));
        assertEquals("Tipo de consulta é obrigatório", excecao.getMessage());
    }

    @Test
    @DisplayName("Resumo do retorno: base, desconto e valor final")
    void resumoDaConsultaDeRetorno() {
        ResumoDaConsulta resumo = calculadora.resumir(TipoConsulta.RETORNO);
        assertAll("resumo do retorno",
                () -> assertEquals(TipoConsulta.RETORNO, resumo.tipo()),
                () -> assertEquals(200.0, resumo.valorBase(), 0.001),
                () -> assertEquals(200.0, resumo.desconto(), 0.001),
                () -> assertEquals(0.0, resumo.valorFinal(), 0.001));
    }

    @Test
    @Disabled("Aguardando a regra de desconto para pacientes idosos")
    @DisplayName("Paciente idoso tem desconto adicional")
    void pacienteIdosoTemDescontoAdicional() {
        fail("Regra ainda não definida pela clínica");
    }
}
