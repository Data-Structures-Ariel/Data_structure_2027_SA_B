package Week07;

public class EDevice {
    private String model;
    public EDevice(String model) { this.model = model; }
    public void printInfo() {
        System.out.println("Device: " + model);
    }
}
