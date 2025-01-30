package piyayotai.suppanat.lab7;

 public abstract class MobileDevice {
    protected String color;
    protected Double price;

    public void setColor(String color){
        this.color = color ;
    }

    public void setPrice(Double price){
        this.price = price;
    }

    public String getColor(){
        return color;
    }

    public Double getPrice(){
        return price;
    }

    public abstract boolean isWatch();

}