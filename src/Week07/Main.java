package Week07;

public class Main {

    static void main() {
        EDevice tv = new SmartTV("Sony-4K");
        EDevice lamp = new SmartLamp("Lux");
        IConnectable vacuum = new RobotVacuum("iRobot");

//        tv.printInfo();
//        tv.connect("Home_Net");

//        IRemoteControllable r1 = new SmartLamp("LED");
//        r1.printInfo();


        if (vacuum instanceof EDevice) {
            ((EDevice) vacuum).printInfo();
        }


    }

    public static void setupHome(EDevice[] devices, String network) {

        for (int i = 0; i < devices.length; i++) {

            devices[i].printInfo();

            if (devices[i] instanceof IConnectable)
                ((IConnectable) devices[i]).connect(network);
            if (devices[i] instanceof IRemoteControllable)
                ((IRemoteControllable) devices[i]).performAction();
        }

    }
}

