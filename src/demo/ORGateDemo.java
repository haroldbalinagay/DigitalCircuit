package demo;
import circuit.*;
import gates.*;
import io.*;

public class ORGateDemo {
    public static void main() {
        // Input wires
        Wire wA = new Wire("A");
        Wire wB = new Wire("B");
        // Output wire
        Wire wOR = new Wire("OR_Q");
        // Input pins drive the shared input wires
        InputPin pinA = new InputPin("PIN_A", wA);
        InputPin pinB = new InputPin("PIN_B", wB);
        Circuit circuit = new Circuit("Basic OR Gate");
        circuit
                .add(pinA)
                .add(pinB)
                .add(new ORGate(wA, wB, wOR))
                .add(new OutputProbe("OUT_OR", wOR));
        TruthTableRunner.run(circuit);
    }
}
