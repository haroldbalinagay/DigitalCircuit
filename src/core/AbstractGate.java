package core;
import circuit.Wire;

public abstract class AbstractGate implements Driveable {
    private final String name;
    private final Wire inputA;
    private final Wire inputB;
    private final Wire output;

    protected AbstractGate(String name, Wire inputA, Wire inputB, Wire output) {
        if (name   == null || name.isBlank()) throw new IllegalArgumentException("Gate name must not be blank.");
        if (inputA == null) throw new IllegalArgumentException("inputA must not be null.");
        if (inputB == null) throw new IllegalArgumentException("inputB must not be null.");
        if (output == null) throw new IllegalArgumentException("output must not be null.");
        this.name   = name;
        this.inputA = inputA;
        this.inputB = inputB;
        this.output = output;
    }
    @Override
    public final void evaluate() {
        boolean a      = inputA.read();
        boolean b      = inputB.read();
        boolean result = computeOutput(a, b);
        output.drive(result);

        System.out.printf("  %-18s  %s  %s  ->  %s%n",
                name,
                inputA,
                inputB,
                output);
    }
    protected abstract boolean computeOutput(boolean a, boolean b);

    @Override
    public final String getName()  { return name; }
    @Override
    public final Wire   getOutput() { return output; }
    protected Wire getInputA() { return inputA; }
    protected Wire getInputB() { return inputB; }
}
