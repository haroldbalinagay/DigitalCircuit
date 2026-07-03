package core;
import circuit.Wire;

public abstract class AbstractGate implements Driveable {
    private String name;
    private Wire inputA;
    private Wire inputB;
    private Wire output;

    protected AbstractGate(String name, Wire inputA, Wire inputB, Wire output) {
        this.name = name;
        this.inputA = inputA;
        this.inputB = inputB;
        this.output = output;
    }

    protected Wire getInputA() {
        return this.inputA;
    }
    protected Wire getInputB() {
        return this.inputB;
    }
    protected abstract boolean computeOutput(boolean a, boolean b);

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Wire getOutput() {
        return this.output;
    }
    @Override
    public void evaluate() {
        boolean signalA = inputA.read();
        boolean signalB = inputB.read();
        boolean result = computeOutput(signalA, signalB);
        IO.println(result);
    }
}
