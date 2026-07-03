package circuit;

public final class Wire {
    private final String name;
    private boolean signal;
    public Wire(String name) {
        if (name == null || name.isBlank()) {
            IO.println("Wire name must not be blank.");
            this.name = "DEFAULT";
            return;
        }
        this.name = name;
        this.signal = false;
    }
    public boolean read() {
        return signal;
    }
    public void drive(boolean signal) {
        this.signal = signal;
    }
    public String getName() {
        return name;
    }
    @Override
    public String toString() {
        return name + "=" + (signal ? "1" : "0");
    }
}
