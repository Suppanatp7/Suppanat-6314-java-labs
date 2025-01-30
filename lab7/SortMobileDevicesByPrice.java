package piyayotai.suppanat.lab7;

import java.util.Arrays;
import java.util.Comparator;

public class SortMobileDevicesByPrice implements Comparator<MobileDevice> {

    @Override
    public int compare(MobileDevice d1, MobileDevice d2) {
        return Double.compare(d1.getPrice(), d2.getPrice());
    }

    public static void main(String[] args) {
        // Create array
        MobileDevice[] devices = new MobileDevice[4];
        devices[0] = new IPadAir("Rose Gold", 19900.0, 64.0);
        devices[1] = new IPadAir("Silver", 24900.0, 256.0);
        devices[2] = new AppleWatch("Silver", 9400.0, "Apple Watch Nike SE GPS");
        devices[3] = new AppleWatch("Space Gray", 12900.0, "Apple Watch Ultra");

        Arrays.sort(devices, new SortMobileDevicesByPrice());

        // Display
        System.out.println("Mobile devices sorted by price:");
        for (MobileDevice device : devices) {
            System.out.println(device);
        }
    }
}
