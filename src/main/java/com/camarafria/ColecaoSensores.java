package com.camarafria;

/**
 * Interface da coleção que fornece um iterador de sensores.
 */
public interface ColecaoSensores {

    /**
     * @return um novo iterador para percorrer os sensores da coleção
     */
    IteradorSensores criarIterador();
}
