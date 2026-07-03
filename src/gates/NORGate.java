package gates;
import circuit.Wire;
import core.AbstractGate;

public final class NORGate extends AbstractGate {
    public NORGate(Wire inputA, Wire inputB, Wire output) {
        super("NOR", inputA, inputB, output);
    }

    @Override
    protected boolean computeOutput(boolean a, boolean b) {
        return !(a || b);
    }
}
