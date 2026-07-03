package gates;
import circuit.Wire;
import core.AbstractGate;

public final class NANDGate extends AbstractGate {
    public NANDGate(Wire inputA, Wire inputB, Wire output) {
        super("NAND", inputA, inputB, output);
    }

    @Override
    protected boolean computeOutput(boolean a, boolean b) {
        return !(a && b);
    }
}
