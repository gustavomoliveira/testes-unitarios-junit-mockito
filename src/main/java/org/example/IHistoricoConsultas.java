package org.example;

// ETAPA 5 - FAKE
public interface IHistoricoConsultas {
    void salvaConsulta(Consulta consulta);
    Consulta verificaConsultasAnteriores(int id);
}