package io;
import circuit.Wire;
import core.LogicComponent;

public final class OutputProbe implements LogicComponent {

    private final String name;
    private final Wire monitored;
    public OutputProbe(String name, Wire monitored) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("OutputProbe name must not be blank.");
        if (monitored == null) throw new IllegalArgumentException("monitored wire must not be null.");
        this.name = name;
        this.monitored = monitored;
    }

    @Override
    public void evaluate() {
        System.out.printf("  %-18s  [PROBE]  %s%n", name, monitored);
    }

    @Override public String getName() {
        return name;
    }
}

