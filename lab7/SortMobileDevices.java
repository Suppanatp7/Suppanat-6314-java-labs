package piyayotai.suppanat.lab7;

import java.util.Arrays;
import java.util.Comparator;

public class SortMobileDevices implements Comparator<MobileDevice> {
    @Override
    public int compare(MobileDevice d1, MobileDevice d2) {
        // Compare by price
        int priceComparison = Double.compare(d1.getPrice(), d2.getPrice());
        if (priceComparison != 0) {
            return priceComparison;
        }

        // If prices are the same compare on type
        if (d1 instanceof IPadAir && d2 instanceof IPadAir) {
            // Compare storage, then color
            IPadAir iPad1 = (IPadAir) d1;
            IPadAir iPad2 = (IPadAir) d2;
            int storageComparison = Double.compare(iPad1.getStorage(), iPad2.getStorage());
            if (storageComparison != 0) {
                return storageComparison;
            }
            return iPad1.getColor().compareTo(iPad2.getColor());
        } else if (d1 instanceof AppleWatch && d2 instanceof AppleWatch) {
            // Compare model name, then color
            AppleWatch watch1 = (AppleWatch) d1;
            AppleWatch watch2 = (AppleWatch) d2;
            int modelComparison = watch1.getModelName().compareTo(watch2.getModelName());
            if (modelComparison != 0) {
                return modelComparison;
            }
            return watch1.getColor().compareTo(watch2.getColor());
        } else {
            // Different types: compare by color
            return d1.getColor().compareTo(d2.getColor());
        }
    }

    public static void main(String[] args) {
        // Create array
        MobileDevice[] devices = new MobileDevice[7];
        devices[0] = new IPadAir("Rose Gold", 19900.0, 64.0);
        devices[1] = new IPadAir("Silver", 24900.0, 256.0);
        devices[2] = new IPadAir("Space Gray", 19900.0, 128.0);
        devices[3] = new IPadAir("Silver", 19900.0, 64.0);
        devices[4] = new AppleWatch("Silver", 9400.0, "Apple Watch Nike SE GPS");
        devices[5] = new AppleWatch("Space Gray", 12900.0, "Apple Watch Ultra");
        devices[6] = new AppleWatch("Gold", 12900.0, "Apple Watch Series 7");


        Arrays.sort(devices, new SortMobileDevices());

        // Display
        System.out.println("Mobile devices sorted by multiple criteria:");
        for (MobileDevice device : devices) {
            System.out.println(device);
        }
    }
}
