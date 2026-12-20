package Week07;

public class SmartTV extends EDevice
        implements IConnectable, IRemoteControllable {
    public SmartTV(String model) { super(model); }
    public void connect(String net) {
        System.out.println("TV connected to " + net);
    }
    public void performAction() {
        System.out.println("TV: Playing movie");
    }
}
