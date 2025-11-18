import javax.swing.event.DocumentEvent;

public class Light extends SmartDevice{

   private int brightness;

   public Light(String deviceName){
    super(deviceName);
    this.brightness = 50;
   }

    @Override
    public void performTask(){
        System.out.println("is shining at " + getDeviceName() + " " + brightness + "%");
    }
    public void setBrightness(int brightness){
        if(0 < brightness && brightness < 100){
            System.out.println("geçerli");
        }
        System.out.println("Invalid");
    }
}
