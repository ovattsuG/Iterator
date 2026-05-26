package com.camarafria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class IteradorSensoresTest {

    private MalhaTermica3D malha;

    // Sensores críticos (temperatura > 5.0°C) espalhados em posições distintas
    private final Sensor criticoA = new Sensor("SENSOR-CRITICO-A", 7.5);
    private final Sensor criticoB = new Sensor("SENSOR-CRITICO-B", 10.2);
    private final Sensor criticoC = new Sensor("SENSOR-CRITICO-C", 5.1);

    @BeforeEach
    void setUp() {
        malha = new MalhaTermica3D(2, 3, 4); // 2 camadas, 3 linhas, 4 colunas

        // Preenche toda a malha com sensores normais (temperatura segura ≤ 5.0°C)
        int id = 1;
        for (int c = 0; c < 2; c++) {
            for (int l = 0; l < 3; l++) {
                for (int col = 0; col < 4; col++) {
                    malha.setSensor(c, l, col, new Sensor("SENSOR-" + id++, -2.0 + Math.random() * 5));
                }
            }
        }

        // Sobrescreve 3 posições aleatórias com sensores críticos
        malha.setSensor(0, 1, 2, criticoA);  // camada 0, linha 1, coluna 2
        malha.setSensor(1, 0, 3, criticoB);  // camada 1, linha 0, coluna 3
        malha.setSensor(1, 2, 1, criticoC);  // camada 1, linha 2, coluna 1
    }

    @Test
    @DisplayName("Deve retornar exatamente os 3 sensores críticos, ignorando os demais")
    void deveRetornarApenasSensoresCriticos() {
        IteradorSensores iterador = malha.criarIterador();
        List<Sensor> criticos = new ArrayList<>();

        while (iterador.temProximo()) {
            criticos.add(iterador.proximo());
        }

        assertEquals(3, criticos.size(), "Deve encontrar exatamente 3 sensores críticos");
        assertTrue(criticos.contains(criticoA), "Deve conter o sensor crítico A");
        assertTrue(criticos.contains(criticoB), "Deve conter o sensor crítico B");
        assertTrue(criticos.contains(criticoC), "Deve conter o sensor crítico C");
    }

    @Test
    @DisplayName("Todos os sensores retornados devem ter temperatura acima do limite crítico")
    void todosRetornadosDevemSerCriticos() {
        IteradorSensores iterador = malha.criarIterador();

        while (iterador.temProximo()) {
            Sensor sensor = iterador.proximo();
            assertTrue(sensor.getTemperatura() > 5.0,
                    "Sensor " + sensor.getId() + " com temp " + sensor.getTemperatura() + " não é crítico");
        }
    }

    @Test
    @DisplayName("Deve lançar NoSuchElementException ao chamar proximo() sem elementos")
    void deveLancarExcecaoQuandoNaoHaProximo() {
        IteradorSensores iterador = malha.criarIterador();

        // Consome todos os elementos
        while (iterador.temProximo()) {
            iterador.proximo();
        }

        assertThrows(NoSuchElementException.class, iterador::proximo);
    }

    @Test
    @DisplayName("Malha sem sensores críticos deve retornar iterador vazio")
    void malhaSemCriticosDeveRetornarIteradorVazio() {
        MalhaTermica3D malhaSegura = new MalhaTermica3D(1, 1, 1);
        malhaSegura.setSensor(0, 0, 0, new Sensor("SENSOR-SEGURO", -3.0));

        IteradorSensores iterador = malhaSegura.criarIterador();

        assertFalse(iterador.temProximo(), "Não deve haver sensores críticos");
    }

    @Test
    @DisplayName("Sensor deve expor id e temperatura corretamente")
    void sensorDeveExporAtributos() {
        Sensor s = new Sensor("TEMP-01", 4.5);

        assertEquals("TEMP-01", s.getId());
        assertEquals(4.5, s.getTemperatura());
    }
}
