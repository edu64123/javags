package br.com.fiap.globaljava.modelos;

public class PropriedadeRural {

    private int id;
    private String nome;
    private double area;
    private String proprietario;

    public PropriedadeRural(int id,
                            String nome,
                            double area,
                            String proprietario) {

        this.id = id;
        this.nome = nome;
        this.area = area;
        this.proprietario = proprietario;
    }

    public String monitorarPlantacao() {
        return "Plantacao da propriedade " + nome + " monitorada.";
    }

    @Override
    public String toString() {
        return nome + " - " + proprietario;
    }
}