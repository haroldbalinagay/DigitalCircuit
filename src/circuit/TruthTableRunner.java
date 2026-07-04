package circuit;

import core.LogicComponent;
import io.InputPin;
import io.OutputProbe;
import java.util.ArrayList;
import java.util.List;
public final class TruthTableRunner {
    private TruthTableRunner() { /* utility class -- no instantiation */ }
    public static void run(Circuit circuit) {
        final int SEPARATOR = 60;
        List<InputPin> pins = new ArrayList<>();
        List<OutputProbe> probes = new ArrayList<>();
        for (LogicComponent c : circuit.getComponents()) {
            if (c instanceof InputPin ip) pins.add(ip);
            if (c instanceof OutputProbe op) probes.add(op);
        }
        if (pins.isEmpty()) {
            IO.println("No InputPin instances found in circuit '" + circuit.getName() + "'.");
            return;
        }
        int rows = 1 << pins.size();   // 2^n
        IO.println();
        IO.println("=".repeat(SEPARATOR));
        IO.println("  Truth Table : " + circuit.getName());
        IO.println("=".repeat(SEPARATOR));
        StringBuilder header = new StringBuilder("  ");
        for (InputPin p : pins) header.append(String.format("%-8s", p.getName()));
        header.append("  |  ");
        for (OutputProbe p : probes) header.append(String.format("%-8s", p.getName()));
        IO.println(header);
        IO.println("-".repeat(SEPARATOR));
        for (int row = 0; row < rows; row++) {
            // Set input values based on bit position
            for (int i = 0; i < pins.size(); i++) {
                int bit = pins.size() - 1 - i;
                boolean val = ((row >> bit) & 1) == 1;
                pins.get(i).setValue(val);
            }
            SilentEvaluator.evaluate(circuit);
            StringBuilder dataRow = new StringBuilder("  ");
            for (InputPin p : pins) {
                dataRow.append(String.format("%-8s", p.getValue() ? "1" : "0"));
            }
            dataRow.append("  |  ");
            for (OutputProbe p : probes) {
                dataRow.append(String.format("%-8s", readProbeValue(p, circuit)));
            }
            IO.println(dataRow);
        }
        IO.println("-".repeat(SEPARATOR));
    }
    private static String readProbeValue(OutputProbe probe, Circuit circuit) {
        for (LogicComponent c : circuit.getComponents()) {
            if (c instanceof OutputProbe op && op.getName().equals(probe.getName())) {
                java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
                java.io.PrintStream saved = System.out;
                System.setOut(new java.io.PrintStream(baos));
                op.evaluate();
                System.setOut(saved);
                String out = baos.toString();
                return out.contains("=1") ? "1" : "0";
            }
        }
        return "?";
    }

    private static final class SilentEvaluator {
        static void evaluate(Circuit circuit) {
            java.io.PrintStream saved = System.out;
            System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
                @Override
                public void write(int b) { /* discard */ }
            }));
            try {
                for (LogicComponent c : circuit.getComponents()) c.evaluate();
            } finally {
                System.setOut(saved);
            }
        }
    }
}