package org.example;

public class Consulta implements IAuditoria {
    private int id;
    private Paciente paciente;
    private double valor;

    public void setId(int id) {
        this.id = Util.validaEntradaInt(id);
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public int getId() {
        return id;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public void registrarConsulta() {
    }
}
