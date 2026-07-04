package demo;
import circuit.*;
import gates.*;
import io.*;
public class NOTGateDemo {
    public static void main() {
        // Single Input wire
        Wire wA = new Wire("A");
        // Output wire
        Wire wNOT = new Wire("NOT_Q");

        // Single Input pin drives the shared input wire
        InputPin pinA = new InputPin("PIN_A", wA);

        Circuit circuit = new Circuit("Basic NOT Gate");
        circuit
                .add(pinA)
                .add(new NOTGate(wA, wNOT))
                .add(new OutputProbe("OUT_NOT", wNOT));

        TruthTableRunner.run(circuit);
    }
}
