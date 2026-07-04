package demo;
import circuit.*;
import gates.ANDGate;
import io.*;
public final class AndGateDemo {
    void main() {
        //  Input wires
        Wire wA = new Wire("A");
        Wire wB = new Wire("B");
        // Output wire
        Wire wAND = new Wire("AND_Q");
        //  Input pins drive the shared input wires
        InputPin pinA = new InputPin("PIN_A", wA);
        InputPin pinB = new InputPin("PIN_B", wB);
        Circuit circuit = new Circuit("Basic AND Gate");
        circuit
                .add(pinA)
                .add(pinB)
                .add(new ANDGate(wA, wB, wAND))
                .add(new OutputProbe("OUT_AND", wAND));
        TruthTableRunner.run(circuit);
    }
}
