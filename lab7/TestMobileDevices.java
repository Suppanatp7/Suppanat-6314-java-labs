package piyayotai.suppanat.lab7;

public class TestMobileDevices{

    public static void main(String[] args){
        IPadAir ipadAir1 = new IPadAir("Rose Gold", 19900.0, 64.0);
        IPadAir ipadAir2 = new IPadAir("Silver", 24900.0, 256.0);
        AppleWatch appWatch1 = new AppleWatch("Silver", 9400.0, "Apple Wacth Nike SE GPS");

        System.out.println("IPadAir chip name is " + ipadAir1.getchipname());
        if(ipadAir2.isWatch()){
            System.out.println(ipadAir2 + " is a Wacth");
        } else {
            System.out.println(ipadAir2 + " is not a Watch");
        }

        comparePrice(ipadAir1, ipadAir2);
        comparePrice(ipadAir1, appWatch1);

    }
    
    public static void comparePrice(MobileDevice Device1, MobileDevice Device2){
        if(Device1.getPrice() < Device2.getPrice()){
            System.out.println(Device1 + " is cheaper than " + Device2);
        } else if (Device1.getPrice() > Device2.getPrice()) {
            System.out.println(Device2 + " is cheaper than " + Device1);
        } else {
            System.out.println(Device1 + " is as cheap as" + Device2);

        }
    }



}