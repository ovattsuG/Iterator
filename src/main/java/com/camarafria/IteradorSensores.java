package com.camarafria;

/**
 * Interface do iterador para travessia de sensores.
 */
public interface IteradorSensores {

    /**
     * @return true se há mais sensores a percorrer
     */
    boolean temProximo();

    /**
     * @return o próximo sensor da travessia
     * @throws java.util.NoSuchElementException se não houver mais sensores
     */
    Sensor proximo();
}
