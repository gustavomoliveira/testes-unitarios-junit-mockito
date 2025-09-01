package fakes;

import org.example.Consulta;
import org.example.IHistoricoConsultas;

import java.util.ArrayList;
import java.util.List;

// ETAPA 5 - FAKE
public class FakeHistoricoConsultas implements IHistoricoConsultas {

    private List<Consulta> consultas = new ArrayList<>();

    @Override
    public void salvaConsulta(Consulta consulta) {
        consultas.add(consulta);
    }

    @Override
    public Consulta verificaConsultasAnteriores(int id) {
        return consultas.get(id);
    }
}