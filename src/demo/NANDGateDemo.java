package demo;
import circuit.*;
import gates.*;
import io.*;

public class NANDGateDemo {
    public static void main() {
        // Input wires
        Wire wA = new Wire("A");
        Wire wB = new Wire("B");
        // Output wire
        Wire wNAND = new Wire("NAND_Q");

        // Input pins drive the shared input wires
        InputPin pinA = new InputPin("PIN_A", wA);
        InputPin pinB = new InputPin("PIN_B", wB);

        Circuit circuit = new Circuit("Basic NAND Gate");
        circuit
                .add(pinA)
                .add(pinB)
                .add(new NANDGate(wA, wB, wNAND))
                .add(new OutputProbe("OUT_NAND", wNAND));

        TruthTableRunner.run(circuit);
    }
}
