package com.camarafria;

/**
 * Malha térmica tridimensional que armazena sensores da câmara fria.
 * A estrutura interna (matriz 3D) é encapsulada — o cliente
 * acessa os sensores apenas via iterador.
 */
public class MalhaTermica3D implements ColecaoSensores {

    private static final double LIMITE_CRITICO_PADRAO = 5.0;

    private final Sensor[][][] sensores;

    public MalhaTermica3D(int camadas, int linhas, int colunas) {
        this.sensores = new Sensor[camadas][linhas][colunas];
    }

    public void setSensor(int camada, int linha, int coluna, Sensor sensor) {
        sensores[camada][linha][coluna] = sensor;
    }

    @Override
    public IteradorSensores criarIterador() {
        return new IteradorSensoresCriticos(sensores, LIMITE_CRITICO_PADRAO);
    }
}
