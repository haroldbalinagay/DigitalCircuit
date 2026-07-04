package demo;

import circuit.*;
import gates.*;
import io.*;

public final class FullAdderDemo {

    public static void main() {
        IO.println();
        IO.println("DEMO 3 -- Full Adder:");
        // wires
        Wire wA     = new Wire("A");
        Wire wB     = new Wire("B");
        Wire wCin   = new Wire("Cin");
        Wire wSum   = new Wire("SUM");
        Wire wCout  = new Wire("Cout");
        // Needed to pass results to the next
        Wire wAXorB      = new Wire("A_XOR_B");
        Wire wAAndB      = new Wire("A_AND_B");
        Wire wCinAndAXorB = new Wire("Cin_AND_A_XOR_B");

        // 3 Input Pins
        InputPin pinA   = new InputPin("PIN_A",   false, wA);
        InputPin pinB   = new InputPin("PIN_B",   false, wB);
        InputPin pinCin = new InputPin("PIN_Cin", false, wCin);

        // 2 XOR Gates
        XORGate xor1 = new XORGate(wA, wB, wAXorB);             // (A XOR B) for Cout
        XORGate xor2 = new XORGate(wAXorB, wCin, wSum);         // A XOR B XOR Cin

        // 2 AND Gates
        ANDGate and1 = new ANDGate(wA, wB, wAAndB);             // A AND B
        ANDGate and2 = new ANDGate(wCin, wAXorB, wCinAndAXorB); // Cin AND (A XOR B)

        // 1 OR Gate
        ORGate or1 = new ORGate(wAAndB, wCinAndAXorB, wCout);   // (A AND B) OR (Cin AND (A XOR B))

        // 2 Output Probes
        OutputProbe probeSum  = new OutputProbe("PROBE_SUM",  wSum);
        OutputProbe probeCout = new OutputProbe("PROBE_Cout", wCout);

        // adding component to circuit
        Circuit fullAdder = new Circuit("Full Adder");
        fullAdder
                .add(pinA)
                .add(pinB)
                .add(pinCin)
                .add(xor1)
                .add(xor2)
                .add(and1)
                .add(and2)
                .add(or1)
                .add(probeSum)
                .add(probeCout);

        pinA.setValue(true);
        pinB.setValue(true);
        pinCin.setValue(true);

        fullAdder.evaluate(); // Computes the circuit based on the current inputs

        // print truth table
        TruthTableRunner.run(fullAdder);
    }
}
