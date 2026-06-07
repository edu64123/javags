package br.com.fiap.globaljava.modelos;

public class Alerta {

    private int id;
    private String tipo;
    private String descricao;
    private int nivelRisco;

    public Alerta(int id, String tipo, String descricao, int nivelRisco) {
        this.id = id;
        this.tipo = tipo;
        this.descricao = descricao;
        this.nivelRisco = nivelRisco;
    }

    public String gerarAlerta() {
        return "ALERTA [" + tipo + "] - " + descricao +
                " | Nivel de risco: " + nivelRisco;
    }

    @Override
    public String toString() {
        return gerarAlerta();
    }
}