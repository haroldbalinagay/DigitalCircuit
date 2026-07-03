package circuit;

public class Wire {
    private String name;
    private boolean signal;

    public Wire(String name) {
        this.name = name;
        this.signal = false;
    }
    public Wire(String name, boolean signal) {
        this.name = name;
        this.signal = signal;
    }
    public boolean read() {
        return this.signal;
    }
    public String getName() {
        return this.name;
    }
    public void drive(boolean signal) {
        this.signal = signal;
    }
    public String toString() {
        return "Wire name = " + name + " signal = " + signal;
    }
}
