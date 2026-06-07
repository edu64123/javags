package br.com.fiap.globaljava.modelos;

public class Satelite {

    private int id;
    private String nome;
    private double altitude;
    private String status;

    public Satelite(int id, String nome, double altitude, String status) {
        this.id = id;
        this.nome = nome;
        this.altitude = altitude;
        this.status = status;
    }

    public String capturarDados() {
        return "Dados capturados pelo satelite " + nome;
    }

    @Override
    public String toString() {
        return "Satelite{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", altitude=" + altitude +
                ", status='" + status + '\'' +
                '}';
    }
}