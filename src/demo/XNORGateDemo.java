package demo;
import circuit.*;
import gates.*;
import io.*;

public class XNORGateDemo {
    public static void main() {
        // Input wires
        Wire wA = new Wire("A");
        Wire wB = new Wire("B");
        // Output wire
        Wire wXNOR = new Wire("XNOR_Q");

        // Input pins drive the shared input wires
        InputPin pinA = new InputPin("PIN_A", wA);
        InputPin pinB = new InputPin("PIN_B", wB);

        Circuit circuit = new Circuit("Basic XNOR Gate");
        circuit
                .add(pinA)
                .add(pinB)
                .add(new XNORGate(wA, wB, wXNOR))
                .add(new OutputProbe("OUT_XNOR", wXNOR));
        TruthTableRunner.run(circuit);
    }
}
