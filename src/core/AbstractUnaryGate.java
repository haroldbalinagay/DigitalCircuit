package core;
import circuit.Wire;

public abstract class AbstractUnaryGate implements Driveable{
    private String name;
    private Wire input;
    private Wire output;

    protected AbstractUnaryGate(String name, Wire input, Wire output){
        this.name = name;
        this.input = input;
        this.output = output;
    }
    protected abstract boolean computeOutput(boolean a);
    protected Wire getInput() {
        return this.input;
    }
    @Override
    public Wire getOutput() {
        return this.output;
    }
    @Override
    public String getName() {
        return this.name;
    }
    @Override
    public void evaluate() {
        boolean signal = input.read();
        boolean result = computeOutput(signal);
        IO.println(result);
    }
}
