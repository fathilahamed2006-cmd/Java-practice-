abstract class SmartDevice {
    final int deviceId;
    SmartDevice(int deviceId) {
        this.deviceId = deviceId;
    }
    abstract void switchOn();
    void switchOff() {
        System.out.println("Device " + deviceId + " is switched OFF");
    }
    void displayDeviceId() {
        System.out.println("Device ID: " + deviceId);
    }
}
class SmartLight extends SmartDevice {
    SmartLight(int id) {
        super(id);
    }
    @Override
    void switchOn() {
        System.out.println("Light is illuminating");
    }
}
class SmartFan extends SmartDevice {
    SmartFan(int id) {
        super(id);
    }
    @Override
    void switchOn() {
        System.out.println("Fan is rotating");
    }
}
class SmartAC extends SmartDevice {
    SmartAC(int id) {
        super(id);
    }
    @Override
    void switchOn() {
        System.out.println("Air Conditioner is cooling");
    }
}
public class SmartHomeDemo {
    public static void main(String[] args) {
        SmartLight light = new SmartLight(101);
        System.out.println("SMART LIGHT");
        light.displayDeviceId();
        light.switchOn();
        light.switchOff();
        System.out.println();
        SmartFan fan = new SmartFan(102);
        System.out.println("SMART FAN");
        fan.displayDeviceId();
        fan.switchOn();
        fan.switchOff();
        System.out.println();
        SmartAC ac = new SmartAC(103);
        System.out.println("SMART AC");
        ac.displayDeviceId();
        ac.switchOn();
        ac.switchOff();
    }
}
