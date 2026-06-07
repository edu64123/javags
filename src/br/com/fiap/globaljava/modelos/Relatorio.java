package br.com.fiap.globaljava.modelos;

import java.util.Date;

public class Relatorio {

    private int id;
    private String resumo;
    private Date dataGeracao;

    public Relatorio(int id, String resumo, Date dataGeracao) {
        this.id = id;
        this.resumo = resumo;
        this.dataGeracao = dataGeracao;
    }

    public String emitirRelatorio() {
        return """
                 RELATORIO 
                Resumo: %s
                Data: %s
                """.formatted(resumo, dataGeracao);
    }

    @Override
    public String toString() {
        return emitirRelatorio();
    }
}