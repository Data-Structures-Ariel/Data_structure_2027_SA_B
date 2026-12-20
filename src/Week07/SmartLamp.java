package Week07;

public class SmartLamp extends EDevice
        implements IRemoteControllable {
    public SmartLamp(String model) { super(model); }
    public void performAction() {
        System.out.println("Lamp: Lighting up");
    }
}
