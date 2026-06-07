package br.com.fiap.globaljava.tests;

import br.com.fiap.globaljava.modelos.*;
import java.util.Date;

public class TesteGeoRocket {

    public static void main(String[] args) {

        Usuario usuario =
                new Usuario(
                        1,
                        "Breno",
                        "breno@email.com",
                        "Sao Paulo"
                );

        Satelite satelite =
                new Satelite(
                        1,
                        "GeoRocket-01",
                        550.0,
                        "Ativo"
                );

        Monitoramento monitoramento =
                new Monitoramento(
                        1,
                        39,
                        20,
                        new Date()
                );

        EventoClimatico evento =
                new EventoClimatico(
                        1,
                        "Queimada",
                        9.5,
                        "Amazonia"
                );

        Alerta alerta =
                new Alerta(
                        1,
                        "Incendio",
                        "Risco elevado de queimadas",
                        10
                );

        PropriedadeRural fazenda =
                new PropriedadeRural(
                        1,
                        "Fazenda Esperanca",
                        500,
                        "Eduardo"
                );

        Relatorio relatorio =
                new Relatorio(
                        1,
                        "Monitoramento realizado com sucesso",
                        new Date()
                );

        System.out.println(" GEO ROCKET ");

        System.out.println(satelite.capturarDados());

        System.out.println(monitoramento.analisarClima());

        System.out.println(
                "Queimada detectada: "
                        + monitoramento.detectarQueimada()
        );

        System.out.println(evento.classificarEvento());

        System.out.println(fazenda.monitorarPlantacao());

        usuario.receberAlerta(alerta);

        System.out.println(relatorio.emitirRelatorio());
    }
}