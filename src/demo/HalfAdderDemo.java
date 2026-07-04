package demo;
import circuit.*;
import gates.*;
import io.*;
public final class HalfAdderDemo {

    public static void main() {
        IO.println();
        IO.println("DEMO 2 -- Half Adder:");
        // Wires
        Wire wA     = new Wire("A");
        Wire wB     = new Wire("B");
        Wire wSum   = new Wire("SUM");
        Wire wCarry = new Wire("CARRY");
        // Components
        InputPin pinA       = new InputPin("PIN_A",  false, wA);
        InputPin    pinB       = new InputPin("PIN_B",  false, wB);
        XORGate xorSum     = new XORGate(wA, wB, wSum);
        ANDGate andCarry   = new ANDGate(wA, wB, wCarry);
        OutputProbe probeSum   = new OutputProbe("PROBE_SUM ",   wSum);
        OutputProbe probeCarry = new OutputProbe("PROBE_CARRY", wCarry);
        Circuit halfAdder = new Circuit("Half Adder");
        halfAdder
                .add(pinA)
                .add(pinB)
                .add(xorSum)
                .add(andCarry)
                .add(probeSum)
                .add(probeCarry);
        // Run a single evaluation with A=1, B=0
        pinA.setValue(true);
        pinB.setValue(false);
        halfAdder.evaluate();
        // Print complete truth table
        TruthTableRunner.run(halfAdder);
    }
}

