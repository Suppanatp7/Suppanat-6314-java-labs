package piyayotai.suppanat.lab7;
public class AppleWatch extends MobileDevice {
    private String modelName;

    public AppleWatch(String color, Double price, String modelName){
        this.color = color;
        this.price = price;
        this.modelName = modelName;

    }

    public void setModelName(String modelName){
        this.modelName = modelName;
    }

    public String getModelName(){
        return modelName;
    }

    public String toString(){
        return "AppleWatch [color = " + getColor() + ", price = " + getPrice() +  ", modelname = " + getModelName() + "]";
    }

    public boolean isWatch(){
        return true;

    }
    
}
