package gates;
import circuit.Wire;
import core.AbstractGate;

public class ANDGate extends AbstractGate {
    protected ANDGate( Wire inputA, Wire inputB, Wire output) {
        super("AND", inputA, inputB, output);
    }

    @Override
    protected boolean computeOutput(boolean a, boolean b) {
        return a && b;
    }
}
