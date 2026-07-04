package demo;
import circuit.*;
import gates.*;
import io.*;

public class NORGateDemo {
    public static void main() {
        // Input wires
        Wire wA = new Wire("A");
        Wire wB = new Wire("B");
        // Output wire
        Wire wNOR = new Wire("NOR_Q");

        // Input pins drive the shared input wires
        InputPin pinA = new InputPin("PIN_A", wA);
        InputPin pinB = new InputPin("PIN_B", wB);

        Circuit circuit = new Circuit("Basic NOR Gate");
        circuit
                .add(pinA)
                .add(pinB)
                .add(new NORGate(wA, wB, wNOR))
                .add(new OutputProbe("OUT_NOR", wNOR));
        TruthTableRunner.run(circuit);
    }
}
