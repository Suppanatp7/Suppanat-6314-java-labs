package piyayotai.suppanat.lab7;
public class IPadAir extends MobileDevice {
    private Double storage;
    private static String CHIP_NAME = "Apple M2";

    public IPadAir(String color,Double price, Double storage){
        this.color = color;
        this.price = price;
        this.storage = storage;
    }

    public void setStorage(Double storage){
        this.storage = storage;
    }

    public Double getStorage() {
        return storage;
    }

    public String getchipname(){
        return CHIP_NAME;
    }

    public String toString(){
        return "IPadAir [color = " + getColor() + ", price = " + getPrice() + ", Storage = " + getStorage() + ", Chip = " + getchipname() + "]";
    }

    public boolean isWatch(){
        return false;
    }
}