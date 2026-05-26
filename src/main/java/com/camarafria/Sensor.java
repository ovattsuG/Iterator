package com.camarafria;

import java.util.Objects;

/**
 * Representa um sensor da câmara fria com identificação e leitura de temperatura.
 */
public final class Sensor {

    private final String id;
    private final double temperatura;

    public Sensor(String id, double temperatura) {
        this.id = Objects.requireNonNull(id, "id não pode ser nulo");
        this.temperatura = temperatura;
    }

    public String getId() {
        return id;
    }

    public double getTemperatura() {
        return temperatura;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sensor sensor)) return false;
        return Double.compare(sensor.temperatura, temperatura) == 0
                && id.equals(sensor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, temperatura);
    }

    @Override
    public String toString() {
        return "Sensor{id='%s', temperatura=%.1f°C}".formatted(id, temperatura);
    }
}
