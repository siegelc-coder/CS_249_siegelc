package edu.siegelc.assign02;

public class SpaceVessel {
    // private variables
    private String vesselName;
    private int length;
    private int weight;

    // set up default values
    public SpaceVessel() {
        this.vesselName = "";
        this.length = 0;
        this.weight = 0;
    }

    // get and return data
    public String getName() {
        return vesselName;
    }

    public int getLength() {
        return length;
    }

    public int getWeight() {
        return weight;
    }

    // define value of data
    public void setName(String name) {
        this.vesselName = name;
    }

    public void setLength(int feet) {
        this.length = feet;
    }

    public void setWeight(int pounds) {
        this.weight = pounds;
    }

    // convert data to meters
    public String getLengthString() {
        double meters = 0.3048 * length;
        return length + " ft. (" + String.format("%.2f", meters) + " m)";
    }

    // convert data to kilograms
    public String getWeightString() {
        double kilograms = 0.4536 * weight;
        return weight + " lbs. (" + String.format("%.2f", kilograms) + " kg)";
    }

    // print output
    @Override
    public String toString() {
        return "NAME: " + vesselName + "\n" +
                "LENGTH: " + getLengthString() + "\n" +
                "WEIGHT: " + getWeightString() + "\n";
    }
}
