package demo;
import circuit.*;
import gates.*;
import io.*;

public class XORGateDemo {
    public static void main() {
        // Input wires
        Wire wA = new Wire("A");
        Wire wB = new Wire("B");
        // Output wire
        Wire wXOR = new Wire("XOR_Q");

        // Input pins drive the shared input wires
        InputPin pinA = new InputPin("PIN_A", wA);
        InputPin pinB = new InputPin("PIN_B", wB);

        Circuit circuit = new Circuit("Basic XOR Gate");
        circuit
                .add(pinA)
                .add(pinB)
                .add(new XORGate(wA, wB, wXOR))
                .add(new OutputProbe("OUT_XOR", wXOR));

        TruthTableRunner.run(circuit);
    }
}
