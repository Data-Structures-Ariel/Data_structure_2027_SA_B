package Week07;

public class RobotVacuum extends EDevice
        implements IConnectable {
    public RobotVacuum(String model) { super(model); }
    public void connect(String net) {
        System.out.println("Vacuum ready on " + net);
    }
}
