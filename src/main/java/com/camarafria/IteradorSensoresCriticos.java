package com.camarafria;

import java.util.NoSuchElementException;

/**
 * Iterador que filtra e retorna apenas sensores com temperatura
 * acima do limite crítico, percorrendo a matriz 3D linearmente.
 */
public class IteradorSensoresCriticos implements IteradorSensores {

    private final Sensor[][][] sensores;
    private final double limiteCritico;

    private int camadaAtual;
    private int linhaAtual;
    private int colunaAtual;
    private Sensor proximoSensor;

    public IteradorSensoresCriticos(Sensor[][][] sensores, double limiteCritico) {
        this.sensores = sensores;
        this.limiteCritico = limiteCritico;
        avancar();
    }

    @Override
    public boolean temProximo() {
        return proximoSensor != null;
    }

    @Override
    public Sensor proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Não há mais sensores críticos na malha");
        }
        Sensor atual = proximoSensor;
        avancar();
        return atual;
    }

    /**
     * Avança os índices da matriz 3D até encontrar o próximo sensor crítico
     * ou esgotar toda a malha.
     */
    private void avancar() {
        proximoSensor = null;
        while (camadaAtual < sensores.length) {
            Sensor sensor = sensores[camadaAtual][linhaAtual][colunaAtual];
            incrementarIndices();

            if (sensor != null && sensor.getTemperatura() > limiteCritico) {
                proximoSensor = sensor;
                return;
            }
        }
    }

    private void incrementarIndices() {
        colunaAtual++;
        if (colunaAtual >= sensores[camadaAtual][linhaAtual].length) {
            colunaAtual = 0;
            linhaAtual++;
            if (linhaAtual >= sensores[camadaAtual].length) {
                linhaAtual = 0;
                camadaAtual++;
            }
        }
    }
}
