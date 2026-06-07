package br.com.fiap.globaljava.modelos;

import java.util.Date;

public class Monitoramento {

    private int id;
    private double temperatura;
    private double umidade;
    private Date data;

    public Monitoramento(int id, double temperatura, double umidade, Date data) {
        this.id = id;
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.data = data;
    }

    public String analisarClima() {

        if (temperatura > 35) {
            return "Temperatura elevada";
        }

        return "Clima normal";
    }

    public boolean detectarQueimada() {
        return temperatura > 35 && umidade < 30;
    }

    @Override
    public String toString() {
        return "Monitoramento{" +
                "id=" + id +
                ", temperatura=" + temperatura +
                ", umidade=" + umidade +
                ", data=" + data +
                '}';
    }
}