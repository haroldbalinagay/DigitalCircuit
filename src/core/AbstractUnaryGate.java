package core;
import circuit.Wire;

public abstract class AbstractUnaryGate implements Driveable {
    private final String name;
    private final Wire input;
    private final Wire output;

    protected AbstractUnaryGate(String name, Wire input, Wire output) {
        if (name   == null || name.isBlank()) throw new IllegalArgumentException("Gate name must not be blank.");
        if (input  == null) throw new IllegalArgumentException("input must not be null.");
        if (output == null) throw new IllegalArgumentException("output must not be null.");
        this.name   = name;
        this.input  = input;
        this.output = output;
    }
    @Override
    public final void evaluate() {
        boolean a = input.read();
        boolean result = computeOutput(a);
        output.drive(result);
        System.out.printf("  %-18s  %-9s         ->  %s%n",
                name,
                input,
                output);
    }
    protected abstract boolean computeOutput(boolean a);
    @Override public final String getName()   {
        return name;
    }
    @Override public final Wire   getOutput() {
        return output;
    }
    protected Wire getInput() {
        return input;
    }
}
