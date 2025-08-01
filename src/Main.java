import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Device[] devices= new Device[3];
      devices[0]=new Smartphone();
      devices[1]=new Tablet();
      devices[2]=new Laptop();
        for(int i=0;i< devices.length;i++){
            Device device= devices[i];
            device.turnOn();
            System.out.println(devices[i].toString());
        }
    }
}