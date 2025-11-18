public class SmartDevice {
    
    private String deviceName;
    private boolean deviceStatus;

    public SmartDevice(String deviceName){

        this.deviceName=deviceName;
        this.deviceStatus=false;



        
    }
            public String getDeviceName(){
            return deviceName;
        }

        public  boolean isDeviceStatus(){
            return deviceStatus;
        }

        public void turnOn(){
            System.out.println( deviceName + " is now ON" );
        }
        public void turnOff(){
            System.out.println(deviceName   +"is now OFF");
        }
        public void performTask(){
            System.out.println("Performing general task for " +deviceName);
        }
}
