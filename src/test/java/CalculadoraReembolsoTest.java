import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import stubs.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraReembolsoTest {
    private CalculadoraReembolso calculadoraReembolso;

    // ETAPA 4 - DUMMY
    private Paciente pacienteDummy;

    private IPlanoSaude planoSaude;

    // ETAPA 9 - HELPER
    private Consulta helperCriaConsulta(double valor) {
        Consulta consulta = new Consulta();
        consulta.setId(1);
        consulta.setPaciente(new Paciente());
        consulta.setValor(valor);

        return consulta;
    }

    // ETAPA 10 - HELPER MARGEM
    private boolean helperComparaValoresIguaisComMargem(double valorEsperado, double valorAtual) {
        double margem = 0.01;
        double diferenca = Math.abs(valorEsperado - valorAtual);

        if (diferenca > margem) {
            return false;
        }

        return true;
    }

    @BeforeEach
    void setUp() {
        // ETAPA 4 - DUMMY
        pacienteDummy = new Paciente();
    }

    // ETAPA 1 - REEMBOLSO BÁSICO
    @Test
    void deveRetornar140QuandoValor200ECobertura70() {
        planoSaude = new StubPlanoSaudeCobertura70();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        double valorTotal = calculadoraReembolso.calculaValorReembolsavel(200, pacienteDummy);

        assertEquals(140, valorTotal);
    }

    // ETAPA 2 - CASOS DE BORDA
    @Test
    void deveRetornar0QuandoValor0ECobertura70() {
        planoSaude = new StubPlanoSaudeCobertura70();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        double valorTotal = calculadoraReembolso.calculaValorReembolsavel(0, pacienteDummy);

        assertEquals(0, valorTotal);
    }

    // ETAPA 2 - CASOS DE BORDA
    @Test
    void deveRetornar0QuandoValor100ECobertura0() {
        planoSaude = new StubPlanoSaudeCasoBorda0();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        double valorTotal = calculadoraReembolso.calculaValorReembolsavel(100, pacienteDummy);

        assertEquals(0, valorTotal);
    }

    // ETAPA 2 - CASOS DE BORDA
    @Test
    void deveRetornar100QuandoValor100ECobertura100() {
        planoSaude = new StubPlanoSaudeCasoBorda100();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        double valorTotal = calculadoraReembolso.calculaValorReembolsavel(100, pacienteDummy);

        assertEquals(100, valorTotal);
    }

    // ETAPA 6 - STUB | ETAPA 9 - HELPER
    @Test
    void deveRetornar50QuandoValor100EStubCobertura50() {
        planoSaude = new StubPlanoSaudeCobertura50();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        Consulta consulta = helperCriaConsulta(100);
        double valorTotal = calculadoraReembolso.calculaValorReembolsavelComHelper(consulta);

        assertEquals(50, valorTotal);
    }

    // ETAPA 6 - STUB | ETAPA 9 - HELPER
    @Test
    void deveRetornar60QuandoValor100EStubCobertura60() {
        planoSaude = new StubPlanoSaudeCobertura60();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        Consulta consulta = helperCriaConsulta(100);
        double valorTotal = calculadoraReembolso.calculaValorReembolsavelComHelper(consulta);

        assertEquals(60, valorTotal);
    }

    // ETAPA 6 - STUB | ETAPA 9 - HELPER
    @Test
    void deveRetornar80QuandoValor100EStubCobertura80() {
        planoSaude = new StubPlanoSaudeCobertura80();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        Consulta consulta = helperCriaConsulta(100);
        double valorTotal = calculadoraReembolso.calculaValorReembolsavelComHelper(consulta);

        assertEquals(80, valorTotal);
    }

    // ETAPA 7 - SPY
    @Test
    void deveRegistrarAuditoriaQuandoCalculaReembolso() {
        planoSaude = new StubPlanoSaudeCobertura70();
        IAuditoria spyAuditoria = Mockito.spy(new Consulta());
        calculadoraReembolso = new CalculadoraReembolso(planoSaude, spyAuditoria);

        calculadoraReembolso.calculaValorReembolsavelComAuditoria(200);

        Mockito.verify(spyAuditoria).registrarConsulta();
    }

    // ETAPA 8 - MOCK
    @Test
    void deveAprovarReembolsoQuandoValorAutorizado() {
        planoSaude = new StubPlanoSaudeCobertura70();
        IAutorizadorReembolso mockAutorizador = Mockito.mock(IAutorizadorReembolso.class);

        Mockito.when(mockAutorizador.ehConsultaAutorizada(500)).thenReturn(true);

        calculadoraReembolso = new CalculadoraReembolso(planoSaude, mockAutorizador);

        double resultado = calculadoraReembolso.calculaValorReembolsavelSeAutorizado(500);

        assertEquals(350, resultado);
    }

    // ETAPA 8 - MOCK
    @Test
    void deveReprovarReembolsoQuandoValorNaoAutorizado() {
        planoSaude = new StubPlanoSaudeCobertura70();
        IAutorizadorReembolso mockAutorizador = Mockito.mock(IAutorizadorReembolso.class);

        Mockito.when(mockAutorizador.ehConsultaAutorizada(1000)).thenReturn(false);

        calculadoraReembolso = new CalculadoraReembolso(planoSaude, mockAutorizador);

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            calculadoraReembolso.calculaValorReembolsavelSeAutorizado(1000);
        });
    }

    // ETAPA 10 - HELPER MARGEM
    @Test
    void deveRetornar140QuandoValor200ECobertura70UsandoHelper() {
        planoSaude = new StubPlanoSaudeCobertura70();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        double valorTotal = calculadoraReembolso.calculaValorReembolsavel(200, pacienteDummy);

        Assertions.assertTrue(helperComparaValoresIguaisComMargem(140.0, valorTotal));
    }

    // ETAPA 11 - REGRA DE TETO
    @Test
    void deveRetornarValorCalculadoQuandoMenorQue150() {
        planoSaude = new StubPlanoSaudeCobertura70();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        double valorTota = calculadoraReembolso.calculaValorReembolsavelComLimite(100);

        assertEquals(70, valorTota);
    }

    // ETAPA 11 - REGRA DE TETO
    @Test
    void deveRetornar150QuandoCalculoExcedeLimite() {
        planoSaude = new StubPlanoSaudeCobertura70();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        double valorTota = calculadoraReembolso.calculaValorReembolsavelComLimite(300);

        assertEquals(150, valorTota);
    }

    // ETAPA 11 - REGRA DE TETO
    @Test
    void deveRetornar150QuandoCalculoExatoNoLimite() {
        planoSaude = new StubPlanoSaudeCobertura50();
        calculadoraReembolso = new CalculadoraReembolso(planoSaude);

        double valorTota = calculadoraReembolso.calculaValorReembolsavelComLimite(300);

        assertEquals(150, valorTota);
    }

    // ETAPA 12 - INTEGRAÇÃO
    @Test
    void deveProcessarReembolsoCompletoUsandoTodosComponentes() {
        IPlanoSaude stubPlano = new StubPlanoSaudeCobertura70();
        IAutorizadorReembolso mockAutorizador = Mockito.mock(IAutorizadorReembolso.class);
        IAuditoria spyAuditoria = Mockito.spy(new Consulta());

        Mockito.when(mockAutorizador.ehConsultaAutorizada(200)).thenReturn(true);

        Consulta consulta = helperCriaConsulta(200);
        calculadoraReembolso = new CalculadoraReembolso(stubPlano, mockAutorizador, spyAuditoria);

        double resultado = calculadoraReembolso.calculaReembolsoCompleto(consulta);

        assertEquals(140, resultado);
        Mockito.verify(spyAuditoria).registrarConsulta();
        Mockito.verify(mockAutorizador).ehConsultaAutorizada(200);
    }
}