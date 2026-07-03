package gates;
import circuit.Wire;
import core.AbstractUnaryGate;

public final class NOTGate extends AbstractUnaryGate {
    public NOTGate(String name, Wire input, Wire output) {
        super("NOT", input, output);
    }

    @Override
    protected boolean computeOutput(boolean a) {
        return !a;
    }
}