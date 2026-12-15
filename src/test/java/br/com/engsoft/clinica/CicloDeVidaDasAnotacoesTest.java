package br.com.engsoft.clinica;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@DisplayName("Ciclo de vida das anotações")
@Tag("exemplo")
class CicloDeVidaDasAnotacoesTest {

    private CalculadoraDeConsulta calculadora;

    @BeforeAll
    static void antesDeTodos() {
        System.out.println("@BeforeAll   -> uma vez, antes de todos os testes");
    }

    @BeforeEach
    void antesDeCada() {
        calculadora = new CalculadoraDeConsulta();
        System.out.println("  @BeforeEach -> cria uma calculadora nova");
    }

    @Test
    void consultaParticular() {
        System.out.println("    @Test     -> consultaParticular");
        assertEquals(200.0, calculadora.calcularValor(TipoConsulta.PARTICULAR), 0.001);
    }

    @Test
    void consultaComConvenio() {
        System.out.println("    @Test     -> consultaComConvenio");
        assertEquals(140.0, calculadora.calcularValor(TipoConsulta.CONVENIO), 0.001);
    }

    @AfterEach
    void depoisDeCada() {
        System.out.println("  @AfterEach  -> limpa o que o teste usou");
    }

    @AfterAll
    static void depoisDeTodos() {
        System.out.println("@AfterAll    -> uma vez, depois de todos os testes");
    }
}
