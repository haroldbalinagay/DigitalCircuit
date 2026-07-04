package circuit;

import core.LogicComponent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class Circuit {

    private final String name;
    private final List<LogicComponent> components;
    public Circuit(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Circuit name must not be blank.");
        this.name       = name;
        this.components = new ArrayList<>();
    }
    public Circuit add(LogicComponent component) {
        if (component == null) throw new IllegalArgumentException("component must not be null.");
        components.add(component);
        return this;
    }

    public void evaluate() {
        final int SEPARATOR = 60;
        IO.println();
        IO.println("=".repeat(SEPARATOR));
        IO.println("  Circuit : " + name);
        IO.println("=".repeat(SEPARATOR));
        System.out.printf("  %-18s  %-4s  %-4s     %-9s%n",
                "Component", "A", "B", "Output");
        IO.println("-".repeat(SEPARATOR));

        for (LogicComponent c : components) {
            c.evaluate();
        }

        IO.println("-".repeat(SEPARATOR));
    }

    public List<LogicComponent> getComponents() {
        return Collections.unmodifiableList(components);
    }

    public String getName() {
        return name;
    }
}


