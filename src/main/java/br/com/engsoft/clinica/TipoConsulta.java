package br.com.engsoft.clinica;

public enum TipoConsulta {
    PARTICULAR(0.0),
    CONVENIO(0.30),
    RETORNO(1.0);

    private final double desconto;

    TipoConsulta(double desconto) {
        this.desconto = desconto;
    }

    public double getDesconto() {
        return desconto;
    }
}
