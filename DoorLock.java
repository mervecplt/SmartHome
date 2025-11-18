public class DoorLock extends SmartDevice{
    
    private boolean locked;

    public DoorLock(String deviceName){
        super(deviceName);
        this.locked=true;

    }

    @Override
    public void performTask(){
        if(locked == true){
            System.out.println(getDeviceName()+ "is LOCKED");
        }
        System.out.println(getDeviceName() +" is UNLOCKED");
    }
    public void toggleLock(){
        if(locked == true){
            locked = false;
            System.out.println(getDeviceName() + "unlocked.");
        }
        else if(locked == false){
            System.out.println(getDeviceName() + "locked.");
        }
    }

}
