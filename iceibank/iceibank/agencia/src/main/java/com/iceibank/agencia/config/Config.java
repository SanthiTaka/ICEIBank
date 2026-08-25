package com.iceibank.agencia.config;

import java.util.List;

public class Config {

    public static final int OFFSET = 93;

    public static final int NUMERO_AGENCIAS = 3;

    public static final int PORTA_BASE = 4000 + OFFSET;

    public static final List<AgenciaConfig> AGENCIAS = List.of(
            new AgenciaConfig(0, "http://localhost:" + PORTA_BASE),
            new AgenciaConfig(1, "http://localhost:" + (PORTA_BASE + 1)),
            new AgenciaConfig(2, "http://localhost:" + (PORTA_BASE + 2))
    );

    public static int agenciaResponsavel(int idConta) {
        return idConta % NUMERO_AGENCIAS;
    }

    public record AgenciaConfig(int id, String url) {
    }
}