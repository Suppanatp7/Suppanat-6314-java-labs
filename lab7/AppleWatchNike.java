package piyayotai.suppanat.lab7;

public class AppleWatchNike extends AppleWatch implements RunnerStatsCollector, HealthMonitorer {
    private double pace;
    private double totalDistance;
    private double time;
    private double avgHeartRate;
    private double maxHeartRate;
    private double avgSleepHours;


    // Original Constructor 
    public AppleWatchNike(String color, double price, String modelName) {
        super(color, price, modelName);
    }

    // Addition Constructor
    public AppleWatchNike(String color, double price, String modelName, double totalDistance, double avgHeartRate, double avgSleepHours) {
        super(color, price, modelName);
        this.totalDistance = totalDistance;
        this.avgHeartRate = avgHeartRate;
        this.avgSleepHours = avgSleepHours;
    }


    public void displayRunningStats() {
        System.out.println("Total distance run: " + totalDistance + " km");
    }


    public void displayHeartRates() {
        System.out.println("Average heart rate: " + avgHeartRate + " bpm");
    }


    public void displaySleepHours() {
        System.out.println("Average sleep duration: " + avgSleepHours + " hours");
    }

    @Override
    public String toString() {
        return "AppleWatchNike(color: " + getColor() + " price:" + getPrice() + " model name:" + getModelName() + " distance:" + totalDistance + " km)";
    }
}
