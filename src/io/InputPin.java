package io;
import circuit.Wire;
import core.Driveable;

public final class InputPin implements Driveable {
    private final String name;
    private final Wire output;
    private boolean value;

    public InputPin(String name, boolean value, Wire output) {
        if (name   == null || name.isBlank()) throw new IllegalArgumentException("InputPin name must not be blank.");
        if (output == null) throw new IllegalArgumentException("output wire must not be null.");
        this.name   = name;
        this.value  = value;
        this.output = output;
    }

    public InputPin(String name, Wire output) {
        if (name   == null || name.isBlank()) throw new IllegalArgumentException("InputPin name must not be blank.");
        if (output == null) throw new IllegalArgumentException("output wire must not be null.");
        this.name   = name;
        this.output = output;
    }

    public void setValue(boolean value) {
        this.value = value;
    }

    public boolean getValue() {
        return value;
    }

    @Override
    public void evaluate() {
        output.drive(value);
        System.out.printf("  %-18s  value=%d  ->  %s%n",
                name, value ? 1 : 0, output);
    }

    @Override public String getName()   {
        return name;
    }
    @Override public Wire getOutput() {
        return output;
    }
}

