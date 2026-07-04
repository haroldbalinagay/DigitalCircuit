package demo;

import circuit.Wire;
import circuit.Circuit;
import gates.*;
import io.*;

public final class CircuitDemo {

    static void main() {
        IO.println();
        IO.println("  DEMO 1 - Basic Gate Showcase:");
        //  Input wires shared across all gates in this demo
        Wire wA = new Wire("A");
        Wire wB = new Wire("B");
        //  Output wires, one per gate
        Wire wAND  = new Wire("AND_Q");
        Wire wOR   = new Wire("OR_Q");
        Wire wXOR  = new Wire("XOR_Q");
        Wire wNAND = new Wire("NAND_Q");
        Wire wNOR  = new Wire("NOR_Q");
        Wire wXNOR = new Wire("XNOR_Q");
        Wire wNOT  = new Wire("NOT_Q");
        //  Input pins drive the shared input wires
        InputPin pinA = new InputPin("PIN_A", true,  wA);
        InputPin pinB = new InputPin("PIN_B", false, wB);
        //  Build circuit using fluent add()
        Circuit circuit = new Circuit("Basic Gate Showcase  (A=1, B=0)");
        circuit
                .add(pinA)
                .add(pinB)
                .add(new ANDGate (wA, wB, wAND))
                .add(new ORGate  (wA, wB, wOR))
                .add(new XORGate(wA, wB, wXOR))
                .add(new NANDGate(wA, wB, wNAND))
                .add(new NORGate(wA, wB, wNOR))
                .add(new XNORGate(wA, wB, wXNOR))
                .add(new NOTGate (wA,     wNOT))
                .add(new OutputProbe("OUT_AND",  wAND))
                .add(new OutputProbe("OUT_OR",   wOR))
                .add(new OutputProbe("OUT_XOR",  wXOR))
                .add(new OutputProbe("OUT_NAND", wNAND))
                .add(new OutputProbe("OUT_NOR",  wNOR))
                .add(new OutputProbe("OUT_XNOR", wXNOR))
                .add(new OutputProbe("OUT_NOT",  wNOT));

        circuit.evaluate();

        //  Run with A=1, B=1 for comparison
        pinA.setValue(true);
        pinB.setValue(true);
        Circuit circuit2 = new Circuit("Basic Gate Showcase  (A=1, B=1)");
        circuit2
                .add(pinA)
                .add(pinB)
                .add(new ANDGate(wA, wB, wAND))
                .add(new ORGate(wA, wB, wOR))
                .add(new XORGate (wA, wB, wXOR))
                .add(new NANDGate(wA, wB, wNAND))
                .add(new NORGate (wA, wB, wNOR))
                .add(new XNORGate(wA, wB, wXNOR))
                .add(new NOTGate (wA, wNOT))
                .add(new OutputProbe("OUT_AND",  wAND))
                .add(new OutputProbe("OUT_OR",   wOR))
                .add(new OutputProbe("OUT_XOR",  wXOR))
                .add(new OutputProbe("OUT_NAND", wNAND))
                .add(new OutputProbe("OUT_NOR",  wNOR))
                .add(new OutputProbe("OUT_XNOR", wXNOR))
                .add(new OutputProbe("OUT_NOT",  wNOT));
        circuit2.evaluate();
    }
}