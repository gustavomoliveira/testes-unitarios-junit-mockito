package org.example;

// ETAPA 3 - TESTE ISOLADO
public class CalculadoraReembolso{

    // ETAPA 6 - STUB
    private IPlanoSaude planoSaude;

    // ETAPA 7 - SPY
    private IAuditoria auditoria;

    // ETAPA 8 - MOCK
    private IAutorizadorReembolso autorizador;

    public CalculadoraReembolso(IPlanoSaude planoSaude) {
        this.planoSaude = planoSaude;
    }

    public CalculadoraReembolso(IPlanoSaude planoSaude, IAuditoria auditoria) {
        this.planoSaude = planoSaude;
        this.auditoria = auditoria;
    }

    public CalculadoraReembolso(IPlanoSaude planoSaude, IAutorizadorReembolso autorizador) {
        this.planoSaude = planoSaude;
        this.autorizador = autorizador;
    }

    public CalculadoraReembolso(IPlanoSaude planoSaude, IAutorizadorReembolso autorizador, IAuditoria auditoria) {
        this.planoSaude = planoSaude;
        this.autorizador = autorizador;
        this.auditoria = auditoria;
    }

    // ETAPA 1 - REEMBOLSO BÁSICO | ETAPA 4 - DUMMY
    public double calculaValorReembolsavel(double valor, Paciente paciente) {
        int percentualCobertura = planoSaude.retornaPercentualCobertura();

        return  valor * (percentualCobertura / 100.0);
    }

    // ETAPA 9 - HELPER
    public double calculaValorReembolsavelComHelper(Consulta consulta) {
        int percentualCobertura = planoSaude.retornaPercentualCobertura();

        return  consulta.getValor() * (percentualCobertura / 100.0);
    }

    // ETAPA 7 - SPY
    public double calculaValorReembolsavelComAuditoria(double valor) {
        int percentualCobertura = planoSaude.retornaPercentualCobertura();

        double resultado =  valor * (percentualCobertura / 100.0);

        auditoria.registrarConsulta();

        return resultado;
    }

    // ETAPA 8 - MOCK
    public double calculaValorReembolsavelSeAutorizado(double valor) {
        int percentualCobertura = planoSaude.retornaPercentualCobertura();

        if (!autorizador.ehConsultaAutorizada(valor)) {
            throw new IllegalArgumentException("Valor acima do permitido para reembolso.");
        } else {
            return valor * (percentualCobertura / 100.0);
        }
    }

    // ETAPA 11 - REGRA DE TETO
    public double calculaValorReembolsavelComLimite(double valor) {
        int percentualCobertura = planoSaude.retornaPercentualCobertura();
        double valorCalculado =   valor * (percentualCobertura / 100.0);

        return Math.min(valorCalculado, 150.0);
    }

    // ETAPA 12 - INTEGRAÇÃO
    public double calculaReembolsoCompleto(Consulta consulta) {
        if (!autorizador.ehConsultaAutorizada(consulta.getValor())) {
            throw new IllegalArgumentException("Consulta nÃ£o autorizada.");
        }

        int percentualCobertura = planoSaude.retornaPercentualCobertura();
        double valorCalculado = consulta.getValor() * (percentualCobertura / 100.0);

        if (auditoria != null) {
            auditoria.registrarConsulta();
        }

        return Math.min(valorCalculado, 150.0);
    }
}