package br.com.fiap.globaljava.modelos;

public class EventoClimatico {

    private int id;
    private String tipo;
    private double intensidade;
    private String localizacao;

    public EventoClimatico(int id,
                           String tipo,
                           double intensidade,
                           String localizacao) {

        this.id = id;
        this.tipo = tipo;
        this.intensidade = intensidade;
        this.localizacao = localizacao;
    }

    public String classificarEvento() {

        if (intensidade >= 8) {
            return "Evento extremo";
        }

        if (intensidade >= 5) {
            return "Evento moderado";
        }

        return "Evento leve";
    }

    @Override
    public String toString() {
        return tipo + " - " + classificarEvento();
    }
}