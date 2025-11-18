public class PolymorphismDemo {
    
    public static void main(String[] args){

    SmartDevice[] devices = new SmartDevice[4];

    devices[0] = new Light("Kitchen light");
    devices[1] = new Light("Bedroom Light");
    devices[2] = new DoorLock("Front Door");
    devices[3] = new DoorLock("Back Door");



     for (SmartDevice device : devices) {
            System.out.println("----------------------");
            device.turnOn();
            device.performTask(); // polymorphic behavior
            device.turnOff();
        }

    }


}
