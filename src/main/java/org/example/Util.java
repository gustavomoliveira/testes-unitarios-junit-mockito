package org.example;

public class Util {
    public static double validaEntradaDouble(double valor) {
        if (valor < 0.0) {
            throw new IllegalArgumentException("O valor deve ser maior do que 0.");
        }

        return valor;
    }

    public static int validaEntradaInt(int valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor deve ser maior do que 0.");
        }

        return valor;
    }
}
